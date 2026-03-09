package com.example.referral.repository;

import com.example.referral.model.Referral;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ReferralRepository extends JpaRepository<Referral, Long> {
    Optional<Referral> findByCandidateEmailAndCompanyId(String candidateEmail, Long companyId);
}
