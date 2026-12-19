package dev.nishanta.wallet.modules.fraud.service;

import dev.nishanta.wallet.common.exception.FlagAlreadyReviewedException;
import dev.nishanta.wallet.common.exception.InsufficientBalanceException;
import dev.nishanta.wallet.common.exception.NotFoundException;
import dev.nishanta.wallet.modules.fraud.domain.FraudFlag;
import dev.nishanta.wallet.modules.fraud.domain.ReviewDecision;
import dev.nishanta.wallet.modules.fraud.dto.FraudFlagResponse;
import dev.nishanta.wallet.modules.fraud.dto.ReviewedFlagResponse;
import dev.nishanta.wallet.modules.fraud.dto.ReviewSummaryResponse;
import dev.nishanta.wallet.modules.fraud.dto.ReviewResponse;
import dev.nishanta.wallet.modules.fraud.repository.FraudFlagRepository;
import dev.nishanta.wallet.modules.transaction.domain.Transaction;
import dev.nishanta.wallet.modules.transaction.ledger.BalanceCalculator;
import dev.nishanta.wallet.modules.transaction.ledger.LedgerPostingService;
import dev.nishanta.wallet.modules.transaction.repository.TransactionRepository;
import dev.nishanta.wallet.modules.user.domain.User;
import dev.nishanta.wallet.modules.user.repository.UserRepository;
import dev.nishanta.wallet.modules.wallet.domain.Wallet;
import dev.nishanta.wallet.modules.wallet.service.WalletLockingService;
import dev.nishanta.wallet.modules.wallet.service.WalletLockingService.WalletPair;
import dev.nishanta.wallet.modules.audit.service.AuditService;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

// Single responsibility: make admin review decisions on flagged
// transactions. Wallet locking, balance re-verification and ledger
// posting are delegated to their own services.
@Service
public class FraudReviewService {

    private final FraudFlagRepository fraudFlagRepository;
    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;
    private final WalletLockingService walletLockingService;
    private final LedgerPostingService ledgerPostingService;
    private final BalanceCalculator balanceCalculator;
    private final AuditService auditService;
    private final SimpMessagingTemplate messagingTemplate;

    public FraudReviewService(FraudFlagRepository fraudFlagRepository,
                              TransactionRepository transactionRepository,
                              UserRepository userRepository,
                              WalletLockingService walletLockingService,
                              LedgerPostingService ledgerPostingService,
                              BalanceCalculator balanceCalculator,
                              AuditService auditService,
                              SimpMessagingTemplate messagingTemplate) {
        this.fraudFlagRepository = fraudFlagRepository;
        this.transactionRepository = transactionRepository;
        this.userRepository = userRepository;
        this.walletLockingService = walletLockingService;
        this.ledgerPostingService = ledgerPostingService;
        this.balanceCalculator = balanceCalculator;
        this.auditService = auditService;
        this.messagingTemplate = messagingTemplate;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<FraudFlagResponse> listPending(org.springframework.data.domain.Pageable pageable) {
        return fraudFlagRepository.findByReviewed(false, pageable)
                .map(this::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<ReviewedFlagResponse> listReviewed(ReviewDecision decision, Pageable pageable) {
        Page<FraudFlag> flags = decision == null
                ? fraudFlagRepository.findByReviewed(true, pageable)
                : fraudFlagRepository.findByReviewedAndReviewDecision(true, decision, pageable);
        return flags.map(this::toReviewedResponse);
    }

    @Transactional(readOnly = true)
    public ReviewSummaryResponse reviewSummary() {
        return new ReviewSummaryResponse(
                fraudFlagRepository.countByReviewDecision(ReviewDecision.APPROVED),
                fraudFlagRepository.countByReviewDecision(ReviewDecision.REJECTED));
    }

    private ReviewedFlagResponse toReviewedResponse(FraudFlag flag) {
        Transaction transaction = flag.getTransaction();
        User reviewedBy = flag.getReviewedBy();
        User customer = transaction.getFromWallet().getUser();
        return new ReviewedFlagResponse(
                transaction.getId(),
                flag.getRuleTriggered(),
                flag.getRiskScore(),
                flag.getReviewDecision() == null ? "" : flag.getReviewDecision().name(),
                transaction.getAmount(),
                flag.getCreatedAt(),
                flag.getReviewedAt(),
                reviewedBy == null ? null : reviewedBy.getName(),
                flag.getReviewNote(),
                transaction.getFromWallet().getId(),
                customer == null ? null : customer.getName());
    }

    @Transactional
    public ReviewResponse approve(UUID transactionId, String adminEmail, String note) {
        FraudFlag flag = fraudFlagRepository.findByTransactionId(transactionId)
                .orElseThrow(() -> new NotFoundException("No fraud flag for transaction: " + transactionId));

        if (flag.isReviewed()) {
            throw new FlagAlreadyReviewedException("This flag has already been reviewed");
        }

        User admin = userRepository.findByEmail(adminEmail)
                .orElseThrow(() -> new NotFoundException("Admin user not found: " + adminEmail));

        Transaction transaction = flag.getTransaction();

        // Time has passed since this was flagged, so we re-verify the
        // sender still has sufficient balance NOW, not just at the
        // original moment of the transfer attempt.
        WalletPair wallets = walletLockingService.lockForTransfer(
                transaction.getFromWallet().getId(), transaction.getToWallet().getId());
        Wallet fromWallet = wallets.fromWallet();
        Wallet toWallet = wallets.toWallet();

        BigDecimal senderBalance = balanceCalculator.calculateBalance(fromWallet.getId());
        if (senderBalance.compareTo(transaction.getAmount()) < 0) {
            throw new InsufficientBalanceException(
                    "Sender's balance is no longer sufficient to approve this transaction");
        }

        ledgerPostingService.postAndComplete(transaction, fromWallet, toWallet);

        flag.review(admin, ReviewDecision.APPROVED, note);
        fraudFlagRepository.save(flag);

        auditService.logAction("TRANSACTION", transaction.getId(), "APPROVE_FRAUD", admin.getEmail(), "PENDING", "COMPLETED");

        messagingTemplate.convertAndSend("/topic/notifications/" + fromWallet.getId(), 
                "Your pending transfer of Rs. " + transaction.getAmount() + " was APPROVED.");

        return toReviewResponse(transaction, "APPROVED");
    }

    @Transactional
    public ReviewResponse reject(UUID transactionId, String adminEmail, String note) {
        FraudFlag flag = fraudFlagRepository.findByTransactionId(transactionId)
                .orElseThrow(() -> new NotFoundException("No fraud flag for transaction: " + transactionId));

        if (flag.isReviewed()) {
            throw new FlagAlreadyReviewedException("This flag has already been reviewed");
        }

        User admin = userRepository.findByEmail(adminEmail)
                .orElseThrow(() -> new NotFoundException("Admin user not found: " + adminEmail));

        Transaction transaction = flag.getTransaction();
        transaction.markFailed();
        transactionRepository.save(transaction);

        flag.review(admin, ReviewDecision.REJECTED, note);
        fraudFlagRepository.save(flag);

        auditService.logAction("TRANSACTION", transaction.getId(), "REJECT_FRAUD", admin.getEmail(), "PENDING", "FAILED");

        messagingTemplate.convertAndSend("/topic/notifications/" + transaction.getFromWallet().getId(), 
                "Your pending transfer of Rs. " + transaction.getAmount() + " was REJECTED by admin.");

        // No ledger entries ever get created — the money never moves.
        return toReviewResponse(transaction, "REJECTED");
    }

    private FraudFlagResponse toResponse(FraudFlag flag) {
        User customer = flag.getTransaction().getFromWallet().getUser();
        return new FraudFlagResponse(
                flag.getTransaction().getId(),
                flag.getRuleTriggered(),
                flag.getRiskScore(),
                flag.getTransaction().getStatus().name(),
                flag.getTransaction().getAmount(),
                flag.getCreatedAt(),
                flag.getTransaction().getFromWallet().getId(),
                customer == null ? null : customer.getName(),
                customer == null ? null : customer.getEmail(),
                customer == null ? null : customer.getPhoneNumber()
        );
    }

    private ReviewResponse toReviewResponse(Transaction transaction, String decision) {
        return new ReviewResponse(transaction.getId(), decision, transaction.getStatus().name());
    }
}
