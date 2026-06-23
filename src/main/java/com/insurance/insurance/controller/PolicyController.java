package com.insurance.insurance.controller;

import com.insurance.insurance.model.Policy;
import com.insurance.insurance.service.PolicyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;

@Controller
@RequestMapping("/policies")
public class PolicyController {

    @Autowired
    private PolicyService policyService;

    @GetMapping
    public String listPolicies(Model model) {
        System.out.println("📋 Policies list page accessed");
        return "policies/list";
    }

    @GetMapping("/new")
    public String showPolicyForm(Model model) {
        System.out.println("📝 Policy form page accessed");
        return "policies/form";
    }

    // IMPORTANT: This matches the form action
    @PostMapping
    public String savePolicy(@RequestParam String type,
                             @RequestParam BigDecimal premium,
                             @RequestParam BigDecimal coverage,
                             @RequestParam Long userId) {
        System.out.println("💾 Saving policy: " + type + " for user: " + userId);

        try {
            Policy policy = new Policy();
            policy.setType(type);
            policy.setPremium(premium);
            policy.setCoverage(coverage);
            policy.setUserId(userId);
            policy.setPolicyNumber("POL" + System.currentTimeMillis());
            policy.setStartDate(java.time.LocalDate.now());
            policy.setEndDate(java.time.LocalDate.now().plusYears(1));
            policy.setStatus("ACTIVE");

            policyService.savePolicy(policy);
            System.out.println("✅ Policy saved successfully!");
        } catch (Exception e) {
            System.out.println("❌ Error saving policy: " + e.getMessage());
        }

        return "redirect:/policies";
    }
}