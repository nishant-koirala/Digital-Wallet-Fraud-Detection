package dev.nishanta.wallet.modules.fraud.service;

import dev.nishanta.wallet.modules.fraud.domain.FraudConfig;
import dev.nishanta.wallet.modules.fraud.domain.FraudDetectionResult;
import dev.nishanta.wallet.modules.fraud.domain.FraudFlag;
import dev.nishanta.wallet.modules.fraud.domain.FraudSeverity;
import dev.nishanta.wallet.modules.fraud.repository.FraudConfigRepository;
import dev.nishanta.wallet.modules.fraud.repository.FraudFlagRepository;
import dev.nishanta.wallet.modules.fraud.rules.FraudRule;
import dev.nishanta.wallet.modules.transaction.domain.Transaction;
import dev.nishanta.wallet.modules.transaction.repository.TransactionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FraudDetectionServiceTest {

    @Mock
    private FraudConfigRepository fraudConfigRepository;
    @Mock
    private FraudFlagRepository fraudFlagRepository;
    @Mock
    private TransactionRepository transactionRepository;
    @Mock
    private FraudRule firstMinorRule;
    @Mock
    private FraudRule secondMinorRule;
    @Mock
    private Transaction transaction;

    private FraudDetectionService service;

    @BeforeEach
    void setup() {
        service = new FraudDetectionService(fraudConfigRepository, fraudFlagRepository,
                transactionRepository, List.of(firstMinorRule, secondMinorRule));
    }

    @Test
    void evaluateFraud_twoMinorRulesFlagsTransaction() {
        when(fraudConfigRepository.findById(1)).thenReturn(Optional.of(FraudConfig.createDefault()));
        when(firstMinorRule.ruleName()).thenReturn("AMOUNT_THRESHOLD");
        when(firstMinorRule.evaluate(any(Transaction.class), any(FraudConfig.class))).thenReturn(FraudSeverity.MINOR);
        when(secondMinorRule.ruleName()).thenReturn("VELOCITY");
        when(secondMinorRule.evaluate(any(Transaction.class), any(FraudConfig.class))).thenReturn(FraudSeverity.MINOR);

        assertEquals(FraudDetectionResult.FLAGGED, service.evaluateFraud(transaction));

        ArgumentCaptor<FraudFlag> flagCaptor = ArgumentCaptor.forClass(FraudFlag.class);
        verify(fraudFlagRepository).save(flagCaptor.capture());
        assertEquals("AMOUNT_THRESHOLD,VELOCITY", flagCaptor.getValue().getRuleTriggered());
        verify(transaction).markFlagged();
        verify(transactionRepository).save(transaction);
    }
}
