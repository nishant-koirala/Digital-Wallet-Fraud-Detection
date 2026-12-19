package dev.nishanta.wallet.modules.fraud.repository;

import dev.nishanta.wallet.modules.fraud.domain.FraudFlag;
import dev.nishanta.wallet.modules.fraud.domain.ReviewDecision;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface FraudFlagRepository extends JpaRepository<FraudFlag, UUID> {

    Optional<FraudFlag> findByTransactionId(UUID transactionId);

    Page<FraudFlag> findByReviewedAndReviewDecision(boolean reviewed, ReviewDecision decision, Pageable pageable);

    long countByReviewDecision(ReviewDecision decision);

    List<FraudFlag> findByReviewed(boolean reviewed);
    org.springframework.data.domain.Page<FraudFlag> findByReviewed(boolean reviewed, org.springframework.data.domain.Pageable pageable);
}
