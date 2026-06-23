package com.insurance.insurance.service.impl;

import com.insurance.insurance.model.Policy;
import com.insurance.insurance.repository.PolicyRepository;
import com.insurance.insurance.service.PolicyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PolicyServiceImpl implements PolicyService {

    @Autowired
    private PolicyRepository policyRepository;

    @Override
    public List<Policy> getAllPolicies() {
        return policyRepository.findAll();
    }

    @Override
    public Policy savePolicy(Policy policy) {
        return policyRepository.save(policy);
    }

    @Override
    public List<Policy> getPoliciesByUser(Long userId) {
        return policyRepository.findByUserId(userId);
    }

    @Override
    public Policy getPolicyById(Long id) {
        return policyRepository.findById(id).orElse(null);
    }
}