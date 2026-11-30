package com.insurance.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.insurance.enums.PolicyStatus;
import com.insurance.model.InsurancePolicy;

public class PolicyRepository {
	
	  private final List<InsurancePolicy> policies = new ArrayList<>();

	    // Create
	    public void save(InsurancePolicy policy) {
	        policies.add(policy);
	    }

	    // Retrieve all policies
	    public List<InsurancePolicy> findAll() {
	        return new ArrayList<>(policies);
	    }

	    // Find policy by ID
	    public Optional<InsurancePolicy> findById(int policyId) {
	        return policies.stream()
	                .filter(policy -> policy.getPolicyId() == policyId)
	                .findFirst();
	    }

	    // Find policies by sub-category
	    public List<InsurancePolicy> findBySubCategoryId(int subCategoryId) {
	        return policies.stream()
	                .filter(policy -> policy.getSubCategoryId() == subCategoryId)
	                .collect(Collectors.toList());
	    }

	    // Find active policies
	    public List<InsurancePolicy> findActivePolicies() {
	        return policies.stream()
	                .filter(policy -> policy.getStatus() == PolicyStatus.ACTIVE)
	                .collect(Collectors.toList());
	    }

	    // Update policy
	    public boolean update(InsurancePolicy updatedPolicy) {

	        for (int i = 0; i < policies.size(); i++) {

	            if (policies.get(i).getPolicyId()
	                    == updatedPolicy.getPolicyId()) {

	                policies.set(i, updatedPolicy);
	                return true;
	            }
	        }

	        return false;
	    }

	    // Delete policy
	    public boolean deleteById(int policyId) {
	        return policies.removeIf(
	                policy -> policy.getPolicyId() == policyId
	        );
	    }

}
