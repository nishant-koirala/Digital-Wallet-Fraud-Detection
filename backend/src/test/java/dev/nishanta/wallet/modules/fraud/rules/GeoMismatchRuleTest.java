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

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GeoMismatchRuleTest {

    @Mock
    private TransactionRepository transactionRepository;

    @InjectMocks
    private GeoMismatchRule rule;

    private FraudConfig config;
    private Wallet fromWallet;
    private Transaction transaction;

    @BeforeEach
    void setup() {
        config = FraudConfig.createDefault();
        fromWallet = mock(Wallet.class);
        lenient().when(fromWallet.getId()).thenReturn(UUID.randomUUID());

        transaction = mock(Transaction.class);
        lenient().when(transaction.getFromWallet()).thenReturn(fromWallet);
        lenient().when(transaction.getId()).thenReturn(UUID.randomUUID());
    }

    @Test
    void evaluate_noLocationReturnsNone() {
        assertEquals(FraudSeverity.NONE, rule.evaluate(transaction, config));
    }

    @Test
    void evaluate_noPreviousTransactionReturnsNone() {
        locateCurrentTransaction(10, 0, null);
        when(transactionRepository.findFirstByFromWalletIdAndIdNotAndLatitudeIsNotNullOrderByCreatedAtDesc(
                fromWallet.getId(), transaction.getId())).thenReturn(Optional.empty());

        assertEquals(FraudSeverity.NONE, rule.evaluate(transaction, config));
    }

    @Test
    void evaluate_impossibleSpeedReturnsMajor() {
        Transaction previous = previousTransaction(0, 0, LocalDateTime.of(2026, 1, 1, 0, 0));
        locateCurrentTransaction(10, 0, LocalDateTime.of(2026, 1, 1, 1, 0));
        stubPrevious(previous);

        assertEquals(FraudSeverity.MAJOR, rule.evaluate(transaction, config));
    }

    @Test
    void evaluate_longDistanceWithPlausibleSpeedReturnsMinor() {
        Transaction previous = previousTransaction(0, 0, LocalDateTime.of(2026, 1, 1, 0, 0));
        locateCurrentTransaction(10, 0, LocalDateTime.of(2026, 1, 3, 0, 0));
        stubPrevious(previous);

        assertEquals(FraudSeverity.MINOR, rule.evaluate(transaction, config));
    }

    @Test
    void evaluate_shortDistanceReturnsNone() {
        Transaction previous = previousTransaction(0, 0, LocalDateTime.of(2026, 1, 1, 0, 0));
        locateCurrentTransaction(1, 0, LocalDateTime.of(2026, 1, 1, 0, 1));
        stubPrevious(previous);

        assertEquals(FraudSeverity.NONE, rule.evaluate(transaction, config));
    }

    private void locateCurrentTransaction(double latitude, double longitude, LocalDateTime createdAt) {
        when(transaction.getLatitude()).thenReturn(BigDecimal.valueOf(latitude));
        when(transaction.getLongitude()).thenReturn(BigDecimal.valueOf(longitude));
        if (createdAt != null) {
            when(transaction.getCreatedAt()).thenReturn(createdAt);
        }
    }

    private Transaction previousTransaction(double latitude, double longitude, LocalDateTime createdAt) {
        Transaction previous = mock(Transaction.class);
        when(previous.getLatitude()).thenReturn(BigDecimal.valueOf(latitude));
        when(previous.getLongitude()).thenReturn(BigDecimal.valueOf(longitude));
        when(previous.getCreatedAt()).thenReturn(createdAt);
        return previous;
    }

    private void stubPrevious(Transaction previous) {
        when(transactionRepository.findFirstByFromWalletIdAndIdNotAndLatitudeIsNotNullOrderByCreatedAtDesc(
                fromWallet.getId(), transaction.getId())).thenReturn(Optional.of(previous));
    }
}
