package dev.nishanta.wallet.modules.fraud.controller;

import dev.nishanta.wallet.modules.fraud.dto.FraudFlagResponse;
import dev.nishanta.wallet.modules.fraud.dto.ReviewRequest;
import dev.nishanta.wallet.modules.fraud.dto.ReviewResponse;
import dev.nishanta.wallet.modules.fraud.dto.ReviewedFlagResponse;
import dev.nishanta.wallet.modules.fraud.dto.ReviewSummaryResponse;
import dev.nishanta.wallet.modules.fraud.domain.ReviewDecision;
import dev.nishanta.wallet.modules.fraud.service.FraudReviewService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;

import dev.nishanta.wallet.common.constant.ApiRoutes;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(ApiRoutes.FRAUD_FLAG_BASE)
@PreAuthorize("hasRole('ADMIN')")
public class FraudFlagController {

    private final FraudReviewService fraudReviewService;

    public FraudFlagController(FraudReviewService fraudReviewService) {
        this.fraudReviewService = fraudReviewService;
    }

    @GetMapping(ApiRoutes.FRAUD_FLAG_PENDING)
    public org.springframework.data.domain.Page<FraudFlagResponse> listPending(
            @org.springframework.data.web.PageableDefault(sort = "createdAt", direction = org.springframework.data.domain.Sort.Direction.DESC) org.springframework.data.domain.Pageable pageable) {
        return fraudReviewService.listPending(pageable);
    }

    @GetMapping(ApiRoutes.FRAUD_FLAG_REVIEWED)
    public Page<ReviewedFlagResponse> listReviewed(
            @RequestParam(required = false) ReviewDecision decision,
            @PageableDefault(sort = "reviewedAt", direction = Sort.Direction.DESC) Pageable pageable) {
        return fraudReviewService.listReviewed(decision, pageable);
    }

    @GetMapping(ApiRoutes.FRAUD_FLAG_REVIEWED_SUMMARY)
    public ReviewSummaryResponse reviewSummary() {
        return fraudReviewService.reviewSummary();
    }

    @PostMapping(ApiRoutes.FRAUD_FLAG_APPROVE)
    public ReviewResponse approve(@PathVariable UUID transactionId,
                                  @Valid @RequestBody(required = false) ReviewRequest request,
                                  Authentication authentication) {
        String note = request == null ? null : request.note();
        return fraudReviewService.approve(transactionId, authentication.getName(), note);
    }

    @PostMapping(ApiRoutes.FRAUD_FLAG_REJECT)
    public ReviewResponse reject(@PathVariable UUID transactionId,
                                 @Valid @RequestBody(required = false) ReviewRequest request,
                                 Authentication authentication) {
        String note = request == null ? null : request.note();
        return fraudReviewService.reject(transactionId, authentication.getName(), note);
    }
}
