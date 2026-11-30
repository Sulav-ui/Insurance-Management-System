package com.insurance.service;

import java.math.BigDecimal;
import java.util.List;

import com.insurance.enums.CategoryStatus;
import com.insurance.enums.PolicyStatus;
import com.insurance.enums.Role;
import com.insurance.enums.UserStatus;

import com.insurance.model.Category;
import com.insurance.model.SubCategory;
import com.insurance.model.InsurancePolicy;
import com.insurance.model.User;

import com.insurance.repository.CategoryRepository;
import com.insurance.repository.SubCategoryRepository;
import com.insurance.repository.PolicyRepository;
import com.insurance.repository.PolicyApplicationRepository;

import com.insurance.exception.ResourceNotFoundException;
import com.insurance.exception.DuplicateResourceException;
import com.insurance.exception.UnauthorizedAccessException;
import com.insurance.exception.BusinessException;

import com.insurance.util.IdGenerator;
import com.insurance.util.ValidationUtil;

public class PolicyService {

    private final CategoryRepository categoryRepository;
    private final SubCategoryRepository subCategoryRepository;
    private final PolicyRepository policyRepository;
    private final PolicyApplicationRepository applicationRepository;

    // Constructor-based dependency injection
    public PolicyService(
            CategoryRepository categoryRepository,
            SubCategoryRepository subCategoryRepository,
            PolicyRepository policyRepository,
            PolicyApplicationRepository applicationRepository) {

        this.categoryRepository = categoryRepository;
        this.subCategoryRepository = subCategoryRepository;
        this.policyRepository = policyRepository;
        this.applicationRepository = applicationRepository;
    }

    // ==========================================
    // ADD INSURANCE POLICY
    // ==========================================

    public InsurancePolicy addPolicy(
            User admin,
            int subCategoryId,
            String policyName,
            String description,
            BigDecimal premium,
            BigDecimal coverageAmount,
            int duration) {

        validateAdmin(admin);

        validateSubCategory(subCategoryId);

        validatePolicyDetails(
                policyName,
                premium,
                coverageAmount,
                duration
        );

        validateDuplicate(
                subCategoryId, policyName, -1);

        InsurancePolicy policy = new InsurancePolicy(
                IdGenerator.generatePolicyId(),
                subCategoryId,
                policyName.trim(),
                description,
                premium,
                coverageAmount,
                duration,
                PolicyStatus.ACTIVE
        );

        policyRepository.save(policy);

        return policy;
    }

    // ==========================================
    // VIEW ALL POLICIES - ADMIN
    // ==========================================

    public List<InsurancePolicy> getAllPolicies(User admin) {

        validateAdmin(admin);

        return policyRepository.findAll();
    }

    // ==========================================
    // VIEW ACTIVE POLICIES - CUSTOMER
    // ==========================================

    public List<InsurancePolicy> getActivePolicies() {

        return policyRepository.findActivePolicies()
                .stream()
                .filter(policy ->
                        isSubCategoryActive(
                                policy.getSubCategoryId()))
                .toList();
    }

    // ==========================================
    // GET POLICIES BY SUB-CATEGORY
    // ==========================================

    public List<InsurancePolicy> getPoliciesBySubCategory(
            int subCategoryId) {

        validateSubCategory(subCategoryId);

        return policyRepository
                .findBySubCategoryId(subCategoryId)
                .stream()
                .filter(policy ->
                        policy.getStatus() == PolicyStatus.ACTIVE)
                .toList();
    }

    // ==========================================
    // GET POLICY BY ID
    // ==========================================

    public InsurancePolicy getPolicyById(int policyId) {

        ValidationUtil.validatePositiveNumber(
                policyId, "Policy ID");

        return policyRepository.findById(policyId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Policy not found"));
    }

    // ==========================================
    // UPDATE INSURANCE POLICY
    // ==========================================

    public InsurancePolicy updatePolicy(
            User admin,
            int policyId,
            int subCategoryId,
            String policyName,
            String description,
            BigDecimal premium,
            BigDecimal coverageAmount,
            int duration,
            PolicyStatus status) {

        validateAdmin(admin);

        getPolicyById(policyId);

        validateSubCategory(subCategoryId);

        validatePolicyDetails(
                policyName,
                premium,
                coverageAmount,
                duration
        );

        ValidationUtil.validateNotNull(
                status, "Policy status");

        validateDuplicate(
                subCategoryId,
                policyName,
                policyId
        );

        InsurancePolicy updatedPolicy = new InsurancePolicy(
                policyId,
                subCategoryId,
                policyName.trim(),
                description,
                premium,
                coverageAmount,
                duration,
                status
        );

        policyRepository.update(updatedPolicy);

        return updatedPolicy;
    }

    // ==========================================
    // DELETE INSURANCE POLICY
    // ==========================================

    public void deletePolicy(User admin, int policyId) {

        validateAdmin(admin);

        getPolicyById(policyId);

        if (!applicationRepository
                .findByPolicyId(policyId)
                .isEmpty()) {

            throw new BusinessException(
                    "Cannot delete policy containing applications");
        }

        policyRepository.deleteById(policyId);
    }

    // ==========================================
    // VALIDATE POLICY DETAILS
    // ==========================================

    private void validatePolicyDetails(
            String policyName,
            BigDecimal premium,
            BigDecimal coverageAmount,
            int duration) {

        ValidationUtil.validateRequired(
                policyName, "Policy name");

        ValidationUtil.validatePositiveAmount(
                premium, "Premium amount");

        ValidationUtil.validatePositiveAmount(
                coverageAmount, "Coverage amount");

        ValidationUtil.validatePositiveNumber(
                duration, "Duration");
    }

    // ==========================================
    // VALIDATE SUB-CATEGORY
    // ==========================================

    private void validateSubCategory(int subCategoryId) {

        ValidationUtil.validatePositiveNumber(
                subCategoryId, "Sub-category ID");

        SubCategory subCategory = subCategoryRepository
                .findById(subCategoryId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Sub-category not found"));

        if (subCategory.getStatus() != CategoryStatus.ACTIVE) {

            throw new BusinessException(
                    "Sub-category is inactive");
        }

        Category category = categoryRepository
                .findById(subCategory.getCategoryId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Parent category not found"));

        if (category.getStatus() != CategoryStatus.ACTIVE) {

            throw new BusinessException(
                    "Parent category is inactive");
        }
    }

    // ==========================================
    // CHECK SUB-CATEGORY AVAILABILITY
    // ==========================================

    private boolean isSubCategoryActive(int subCategoryId) {

        return subCategoryRepository
                .findById(subCategoryId)
                .filter(subCategory ->
                        subCategory.getStatus()
                                == CategoryStatus.ACTIVE)
                .flatMap(subCategory ->
                        categoryRepository.findById(
                                subCategory.getCategoryId()))
                .filter(category ->
                        category.getStatus()
                                == CategoryStatus.ACTIVE)
                .isPresent();
    }

    // ==========================================
    // VALIDATE DUPLICATE POLICY
    // ==========================================

    private void validateDuplicate(
            int subCategoryId,
            String policyName,
            int excludedId) {

        boolean duplicate = policyRepository
                .findBySubCategoryId(subCategoryId)
                .stream()
                .anyMatch(policy ->
                        policy.getPolicyName()
                                .equalsIgnoreCase(
                                        policyName.trim())
                        && policy.getPolicyId() != excludedId);

        if (duplicate) {

            throw new DuplicateResourceException(
                    "Policy already exists in this sub-category");
        }
    }

    // ==========================================
    // ADMIN AUTHORIZATION
    // ==========================================

    private void validateAdmin(User admin) {

        if (admin == null
                || admin.getRole() != Role.ADMIN
                || admin.getStatus() != UserStatus.ACTIVE) {

            throw new UnauthorizedAccessException(
                    "Access denied. Admin privileges required");
        }
    }
}