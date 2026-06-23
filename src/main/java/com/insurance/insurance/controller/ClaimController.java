package com.insurance.insurance.controller;

import com.insurance.insurance.model.Claim;
import com.insurance.insurance.service.ClaimService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;

@Controller
@RequestMapping("/claims")
public class ClaimController {

    @Autowired
    private ClaimService claimService;

    @GetMapping
    public String listClaims(Model model) {
        System.out.println("📋 Claims list page accessed");
        return "claims/list";
    }

    @GetMapping("/new")
    public String showClaimForm(Model model) {
        System.out.println("📝 Claim form page accessed");
        return "claims/form";
    }

    // IMPORTANT: This matches the form action
    @PostMapping
    public String saveClaim(@RequestParam String description,
                            @RequestParam BigDecimal amount,
                            @RequestParam Long userId,
                            @RequestParam Long policyId) {
        System.out.println("💾 Saving claim: " + description);

        try {
            Claim claim = new Claim();
            claim.setDescription(description);
            claim.setAmount(amount);
            claim.setUserId(userId);
            claim.setPolicyId(policyId);
            claim.setClaimNumber("CLM" + System.currentTimeMillis());

            claimService.saveClaim(claim);
            System.out.println("✅ Claim saved successfully!");
        } catch (Exception e) {
            System.out.println("❌ Error saving claim: " + e.getMessage());
        }

        return "redirect:/claims";
    }

    @PostMapping("/{id}/approve")
    public String approveClaim(@PathVariable Long id) {
        System.out.println("✅ Approving claim: " + id);
        claimService.updateClaimStatus(id, "APPROVED");
        return "redirect:/claims";
    }

    @PostMapping("/{id}/reject")
    public String rejectClaim(@PathVariable Long id) {
        System.out.println("✅ Rejecting claim: " + id);
        claimService.updateClaimStatus(id, "REJECTED");
        return "redirect:/claims";
    }
}