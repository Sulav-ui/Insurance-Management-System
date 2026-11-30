package com.insurance.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.insurance.enums.ApplicationStatus;
import com.insurance.model.PolicyApplication;

public class PolicyApplicationRepository {
	private final List<PolicyApplication> applications =
            new ArrayList<>();

    // Create application
    public void save(PolicyApplication application) {
        applications.add(application);
    }

    // Retrieve all applications
    public List<PolicyApplication> findAll() {
        return new ArrayList<>(applications);
    }

    // Find application by ID
    public Optional<PolicyApplication> findById(int applicationId) {
        return applications.stream()
                .filter(app -> app.getApplicationId() == applicationId)
                .findFirst();
    }

    // Find applications by customer ID
    public List<PolicyApplication> findByUserId(int userId) {
        return applications.stream()
                .filter(app -> app.getUserId() == userId)
                .collect(Collectors.toList());
    }

    // Find applications by policy ID
    public List<PolicyApplication> findByPolicyId(int policyId) {
        return applications.stream()
                .filter(app -> app.getPolicyId() == policyId)
                .collect(Collectors.toList());
    }

    // Find applications by status
    public List<PolicyApplication> findByStatus(
            ApplicationStatus status) {

        return applications.stream()
                .filter(app -> app.getStatus() == status)
                .collect(Collectors.toList());
    }

    // Find active applications belonging to a customer
    public List<PolicyApplication> findActiveByUserId(int userId) {
        return applications.stream()
                .filter(app -> app.getUserId() == userId
                        && app.getStatus() == ApplicationStatus.ACTIVE)
                .collect(Collectors.toList());
    }

    // Update application
    public boolean update(PolicyApplication updatedApplication) {

        for (int i = 0; i < applications.size(); i++) {

            if (applications.get(i).getApplicationId()
                    == updatedApplication.getApplicationId()) {

                applications.set(i, updatedApplication);
                return true;
            }
        }

        return false;
    }

    // Delete application
    public boolean deleteById(int applicationId) {
        return applications.removeIf(
                app -> app.getApplicationId() == applicationId
        );
    }

}
