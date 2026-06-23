package com.insurance.insurance.service;


import com.insurance.insurance.model.Claim;

import java.util.List;

public interface ClaimService {
    List<Claim> getAllClaims();
    Claim saveClaim(Claim claim);
    List<Claim> getClaimsByUser(Long userId);
    Claim updateClaimStatus(Long claimId, String status);
    Claim getClaimById(Long id);
}