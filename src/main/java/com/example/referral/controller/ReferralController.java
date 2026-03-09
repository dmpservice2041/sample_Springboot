package com.example.referral.controller;

import com.example.referral.model.Referral;
import com.example.referral.service.ReferralService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/referrals")
public class ReferralController {

    private final ReferralService referralService;

    public ReferralController(ReferralService referralService) {
        this.referralService = referralService;
    }

    @PostMapping
    public ResponseEntity<String> createReferral(@RequestBody Referral referral) {
        String message = referralService.createReferral(referral);

        if (message.equals("Candidate already referred to this company")) {
            return ResponseEntity.badRequest().body(message);
        }

        return ResponseEntity.ok(message);
    }
}
