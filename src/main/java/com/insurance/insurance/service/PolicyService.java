package com.insurance.insurance.service;


import com.insurance.insurance.model.Policy;

import java.util.List;

public interface PolicyService {
    List<Policy> getAllPolicies();
    Policy savePolicy(Policy policy);
    List<Policy> getPoliciesByUser(Long userId);
    Policy getPolicyById(Long id);
}