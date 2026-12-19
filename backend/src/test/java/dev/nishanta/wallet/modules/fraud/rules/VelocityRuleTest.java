package dev.nishanta.wallet.modules.fraud.rules;

import dev.nishanta.wallet.modules.fraud.domain.FraudConfig;
import dev.nishanta.wallet.modules.fraud.domain.FraudSeverity;
import dev.nishanta.wallet.modules.transaction.domain.Transaction;
import dev.nishanta.wallet.modules.transaction.repository.TransactionRepository;
import dev.nishanta.wallet.modules.wallet.domain.Wallet;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class VelocityRuleTest {

    @Mock
    private TransactionRepository transactionRepository;

    @InjectMocks
    private VelocityRule rule;

    private FraudConfig config;
    private Transaction transaction;
    private Wallet fromWallet;

    @BeforeEach
    void setup() {
        config = FraudConfig.createDefault();
        fromWallet = mock(Wallet.class);
        when(fromWallet.getId()).thenReturn(UUID.randomUUID());
        transaction = mock(Transaction.class);
        when(transaction.getFromWallet()).thenReturn(fromWallet);
    }

    @Test
    void evaluate_coldStart() {
        stubWindowCounts(3, 0);

        assertEquals(FraudSeverity.NONE, rule.evaluate(transaction, config));
    }

    @Test
    void evaluate_normalActivity() {
        stubWindowCounts(2, 12);

        assertEquals(FraudSeverity.NONE, rule.evaluate(transaction, config));
    }

    @Test
    void evaluate_minorActivity() {
        stubWindowCounts(8, 12);

        assertEquals(FraudSeverity.MINOR, rule.evaluate(transaction, config));
    }

    @Test
    void evaluate_majorActivity() {
        stubWindowCounts(11, 12);

        assertEquals(FraudSeverity.MAJOR, rule.evaluate(transaction, config));
    }

    private void stubWindowCounts(long currentWindowCount, long historicalTotal) {
        when(transactionRepository.countByFromWalletIdAndCreatedAtBetween(
                any(UUID.class), any(LocalDateTime.class), any(LocalDateTime.class)))
                .thenReturn(currentWindowCount, historicalTotal);
    }
}
