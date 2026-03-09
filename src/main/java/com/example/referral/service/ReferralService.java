package com.example.referral.service;

import com.example.referral.model.Referral;
import com.example.referral.repository.ReferralRepository;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class ReferralService {

    private final ReferralRepository referralRepository;

    public ReferralService(ReferralRepository referralRepository) {
        this.referralRepository = referralRepository;
    }

    public String createReferral(Referral referral) {
        Optional<Referral> existingReferral = referralRepository.findByCandidateEmailAndCompanyId(
                referral.getCandidateEmail(), referral.getCompanyId());

        if (existingReferral.isPresent()) {
            return "Candidate already referred to this company";
        }

        referralRepository.save(new Referral(
                referral.getUserId(),
                referral.getCandidateEmail(),
                referral.getCompanyId()
        ));
        
        return "Referral created successfully";
    }
}
