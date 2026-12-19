package dev.nishanta.wallet.startup;

import dev.nishanta.wallet.modules.transaction.domain.EntryType;
import dev.nishanta.wallet.modules.transaction.domain.LedgerEntry;
import dev.nishanta.wallet.modules.transaction.domain.Transaction;
import dev.nishanta.wallet.modules.transaction.repository.LedgerEntryRepository;
import dev.nishanta.wallet.modules.transaction.repository.TransactionRepository;
import dev.nishanta.wallet.modules.user.domain.Role;
import dev.nishanta.wallet.modules.user.domain.User;
import dev.nishanta.wallet.modules.user.repository.UserRepository;
import dev.nishanta.wallet.modules.wallet.domain.Wallet;
import dev.nishanta.wallet.modules.wallet.domain.WalletType;
import dev.nishanta.wallet.modules.wallet.repository.WalletRepository;
import dev.nishanta.wallet.modules.wallet.service.MintWalletProvider;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import dev.nishanta.wallet.modules.kyc.domain.KycDocument;
import dev.nishanta.wallet.modules.kyc.repository.KycRepository;
import dev.nishanta.wallet.modules.fraud.domain.FraudFlag;
import dev.nishanta.wallet.modules.fraud.repository.FraudFlagRepository;

@Service
public class SeedService {

    private final MintWalletProvider mintWalletProvider;
    private final UserRepository userRepository;
    private final WalletRepository walletRepository;
    private final TransactionRepository transactionRepository;
    private final LedgerEntryRepository ledgerEntryRepository;
    private final dev.nishanta.wallet.modules.merchant.repository.MerchantRepository merchantRepository;
    private final KycRepository kycRepository;
    private final FraudFlagRepository fraudFlagRepository;

    public SeedService(MintWalletProvider mintWalletProvider,
                       UserRepository userRepository,
                       WalletRepository walletRepository,
                       TransactionRepository transactionRepository,
                       LedgerEntryRepository ledgerEntryRepository,
                       dev.nishanta.wallet.modules.merchant.repository.MerchantRepository merchantRepository,
                       KycRepository kycRepository,
                       FraudFlagRepository fraudFlagRepository) {
        this.mintWalletProvider = mintWalletProvider;
        this.userRepository = userRepository;
        this.walletRepository = walletRepository;
        this.transactionRepository = transactionRepository;
        this.ledgerEntryRepository = ledgerEntryRepository;
        this.merchantRepository = merchantRepository;
        this.kycRepository = kycRepository;
        this.fraudFlagRepository = fraudFlagRepository;
    }

    @Transactional
    public SeedResponse seed() {
        Wallet mintWallet = mintWalletProvider.findOrCreateMintWallet();

        User alice = findOrCreateUser("Alice Test", "alice@test.com", Role.USER, "9800000001");
        Wallet aliceWallet = findOrCreateWallet(alice);

        User bob = findOrCreateUser("Bob Test", "bob@test.com", Role.USER, "9800000002");
        Wallet bobWallet = findOrCreateWallet(bob);

        User charlie = findOrCreateUser("Charlie Merchant", "charlie@merchant.com", Role.MERCHANT, "9800000003");
        Wallet charlieWallet = findOrCreateWallet(charlie);
        Wallet charlieMerchantWallet = walletRepository.findByUserIdAndType(charlie.getId(), WalletType.MERCHANT)
                .orElseGet(() -> walletRepository.save(new Wallet(charlie, WalletType.MERCHANT, "NPR")));
        
        dev.nishanta.wallet.modules.merchant.domain.MerchantProfile charlieProfile = 
                merchantRepository.findByWallet_User_Id(charlie.getId())
                .orElseGet(() -> {
                    dev.nishanta.wallet.modules.merchant.domain.MerchantProfile p = 
                        new dev.nishanta.wallet.modules.merchant.domain.MerchantProfile(charlieMerchantWallet, "Charlie's Shop", "Retail", "123456789");
                    p.approve();
                    return merchantRepository.save(p);
                });

        // Seed alice with some starting balance, so transfers can be tested.
        Transaction seedTx = new Transaction(
                "seed-" + System.currentTimeMillis(), mintWallet, aliceWallet,
                new BigDecimal("1000.0000"), "NPR", null, null, null, null);
        transactionRepository.save(seedTx);
        ledgerEntryRepository.save(new LedgerEntry(
                seedTx, mintWallet, new BigDecimal("-1000.0000"), EntryType.DEBIT, "NPR"));
        ledgerEntryRepository.save(new LedgerEntry(
                seedTx, aliceWallet, new BigDecimal("1000.0000"), EntryType.CREDIT, "NPR"));
        seedTx.markCompleted();
        transactionRepository.save(seedTx);

        if (kycRepository.count() == 0) {
            kycRepository.save(new KycDocument(alice, "Citizenship", "123-456-789", "data:image/png;base64,dummyFront1", "data:image/png;base64,dummyBack1"));
            kycRepository.save(new KycDocument(bob, "Passport", "P987654321", "data:image/png;base64,dummyFront2", "data:image/png;base64,dummyBack2"));
        }

        if (fraudFlagRepository.count() == 0) {
            Transaction fraudTx1 = new Transaction("fraud-1", aliceWallet, bobWallet, new BigDecimal("500000"), "NPR", null, null, "device-1", "192.168.1.1");
            fraudTx1.markFlagged();
            transactionRepository.save(fraudTx1);
            fraudFlagRepository.save(new FraudFlag(fraudTx1, "AmountThresholdRule", 80));

            Transaction fraudTx2 = new Transaction("fraud-2", bobWallet, charlieWallet, new BigDecimal("250"), "NPR", new BigDecimal("27.7"), new BigDecimal("85.3"), "device-2", "192.168.1.100");
            fraudTx2.markFlagged();
            transactionRepository.save(fraudTx2);
            fraudFlagRepository.save(new FraudFlag(fraudTx2, "GeoMismatchRule", 95));
        }

        return new SeedResponse(aliceWallet.getId().toString(), bobWallet.getId().toString());
    }

    private User findOrCreateUser(String name, String email, Role role, String phone) {
        return userRepository.findByEmail(email)
                .orElseGet(() -> userRepository.save(new User(name, email, "placeholder", role, phone)));
    }

    private Wallet findOrCreateWallet(User user) {
        return walletRepository.findByUserIdAndType(user.getId(), WalletType.PERSONAL)
                .orElseGet(() -> walletRepository.save(new Wallet(user, WalletType.PERSONAL, "NPR")));
    }

    @Transactional
    public String promoteToAdmin(String email) {
        User user = userRepository.findByEmail(email)
                .orElse(null);
        if (user == null) {
            return "User not found";
        }
        user.setRole(Role.ADMIN);
        userRepository.save(user);
        return "User " + email + " promoted to ADMIN!";
    }
}
