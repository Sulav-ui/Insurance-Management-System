package com.insurance.service;

import java.time.LocalDate;
import java.util.List;

import com.insurance.enums.ApplicationStatus;
import com.insurance.enums.Role;
import com.insurance.enums.UserStatus;

import com.insurance.model.InsurancePolicy;
import com.insurance.model.PolicyApplication;
import com.insurance.model.User;

import com.insurance.repository.PolicyApplicationRepository;

import com.insurance.exception.ResourceNotFoundException;
import com.insurance.exception.DuplicateResourceException;
import com.insurance.exception.UnauthorizedAccessException;
import com.insurance.exception.BusinessException;

import com.insurance.util.IdGenerator;
import com.insurance.util.ValidationUtil;

public class PolicyApplicationService {

    private final PolicyApplicationRepository applicationRepository;
    private final PolicyService policyService;

    // Constructor-based dependency injection
    public PolicyApplicationService(
            PolicyApplicationRepository applicationRepository,
            PolicyService policyService) {

        this.applicationRepository = applicationRepository;
        this.policyService = policyService;
    }

    // ==========================================
    // APPLY FOR INSURANCE POLICY
    // ==========================================

    public PolicyApplication applyForPolicy(
            User customer, int policyId) {

        validateCustomer(customer);

        ValidationUtil.validatePositiveNumber(
                policyId, "Policy ID");

        policyService.getPolicyById(policyId);

        validatePolicyAvailability(policyId);

        boolean duplicate = applicationRepository
                .findByUserId(customer.getUserId())
                .stream()
                .anyMatch(application ->
                        application.getPolicyId() == policyId
                        && (application.getStatus()
                                == ApplicationStatus.PENDING
                        || application.getStatus()
                                == ApplicationStatus.ACTIVE));

        if (duplicate) {

            throw new DuplicateResourceException(
                    "You already have a pending or active application for this policy");
        }

        PolicyApplication application = new PolicyApplication(
                IdGenerator.generateApplicationId(),
                customer.getUserId(),
                policyId,
                LocalDate.now(),
                ApplicationStatus.PENDING
        );

        applicationRepository.save(application);

        return application;
    }

    // ==========================================
    // VIEW ALL APPLICATIONS - ADMIN
    // ==========================================

    public List<PolicyApplication> getAllApplications(
            User admin) {

        validateAdmin(admin);

        return applicationRepository.findAll();
    }

    // ==========================================
    // VIEW PENDING APPLICATIONS - ADMIN
    // ==========================================

    public List<PolicyApplication> getPendingApplications(
            User admin) {

        validateAdmin(admin);

        return applicationRepository.findByStatus(
                ApplicationStatus.PENDING);
    }

    // ==========================================
    // VIEW MY APPLICATIONS - CUSTOMER
    // ==========================================

    public List<PolicyApplication> getMyApplications(
            User customer) {

        validateCustomer(customer);

        return applicationRepository.findByUserId(
                customer.getUserId());
    }

    // ==========================================
    // VIEW MY ACTIVE POLICIES - CUSTOMER
    // ==========================================

    public List<InsurancePolicy> getMyPolicies(
            User customer) {

        validateCustomer(customer);

        return applicationRepository
                .findActiveByUserId(customer.getUserId())
                .stream()
                .map(application ->
                        policyService.getPolicyById(
                                application.getPolicyId()))
                .toList();
    }

    // ==========================================
    // ACTIVATE APPLICATION - ADMIN
    // ==========================================

    public PolicyApplication activateApplication(
            User admin, int applicationId) {

        validateAdmin(admin);

        PolicyApplication application =
                getApplicationById(applicationId);

        if (application.getStatus()
                != ApplicationStatus.PENDING) {

            throw new BusinessException(
                    "Only pending applications can be activated");
        }

        validatePolicyAvailability(
                application.getPolicyId());

        application.setStatus(
                ApplicationStatus.ACTIVE);

        applicationRepository.update(application);

        return application;
    }

    // ==========================================
    // CANCEL APPLICATION - ADMIN
    // ==========================================

    public PolicyApplication cancelApplication(
            User admin, int applicationId) {

        validateAdmin(admin);

        PolicyApplication application =
                getApplicationById(applicationId);

        if (application.getStatus()
                == ApplicationStatus.CANCELLED) {

            throw new BusinessException(
                    "Application is already cancelled");
        }

        application.setStatus(
                ApplicationStatus.CANCELLED);

        applicationRepository.update(application);

        return application;
    }

    // ==========================================
    // GET APPLICATION BY ID
    // ==========================================

    private PolicyApplication getApplicationById(
            int applicationId) {

        ValidationUtil.validatePositiveNumber(
                applicationId, "Application ID");

        return applicationRepository
                .findById(applicationId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Application not found"));
    }

    // ==========================================
    // VALIDATE POLICY AVAILABILITY
    // ==========================================

    private void validatePolicyAvailability(
            int policyId) {

        boolean available = policyService
                .getActivePolicies()
                .stream()
                .anyMatch(policy ->
                        policy.getPolicyId() == policyId);

        if (!available) {

            throw new BusinessException(
                    "Policy is not available");
        }
    }

    // ==========================================
    // CUSTOMER AUTHORIZATION
    // ==========================================

    private void validateCustomer(User customer) {

        if (customer == null
                || customer.getRole() != Role.CUSTOMER
                || customer.getStatus() != UserStatus.ACTIVE) {

            throw new UnauthorizedAccessException(
                    "Access denied. Customer privileges required");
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