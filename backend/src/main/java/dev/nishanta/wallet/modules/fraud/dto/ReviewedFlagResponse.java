package dev.nishanta.wallet.modules.fraud.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record ReviewedFlagResponse(
        UUID transactionId,
        String ruleTriggered,
        int riskScore,
        String decision,
        BigDecimal amount,
        LocalDateTime flaggedAt,
        LocalDateTime reviewedAt,
        String reviewedByName,
        String reviewNote,
        UUID walletId,
        String customerName
) {}
