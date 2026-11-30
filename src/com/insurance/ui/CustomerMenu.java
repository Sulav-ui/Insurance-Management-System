package com.insurance.ui;

import java.util.List;
import java.util.Scanner;

import com.insurance.model.Category;
import com.insurance.model.SubCategory;
import com.insurance.model.InsurancePolicy;
import com.insurance.model.PolicyApplication;
import com.insurance.model.User;

import com.insurance.service.CategoryService;
import com.insurance.service.SubCategoryService;
import com.insurance.service.PolicyService;
import com.insurance.service.PolicyApplicationService;

import com.insurance.util.InputUtil;

public class CustomerMenu {

    private final Scanner scanner;
    private final CategoryService categoryService;
    private final SubCategoryService subCategoryService;
    private final PolicyService policyService;
    private final PolicyApplicationService applicationService;

    // Constructor-based dependency injection
    public CustomerMenu(
            Scanner scanner,
            CategoryService categoryService,
            SubCategoryService subCategoryService,
            PolicyService policyService,
            PolicyApplicationService applicationService) {

        this.scanner = scanner;
        this.categoryService = categoryService;
        this.subCategoryService = subCategoryService;
        this.policyService = policyService;
        this.applicationService = applicationService;
    }

    // ==========================================
    // CUSTOMER DASHBOARD
    // ==========================================

    public void show(User customer) {

        while (true) {

            System.out.println("\n===== CUSTOMER DASHBOARD =====");
            System.out.println("Welcome, " + customer.getName());

            System.out.println("1. Browse Insurance Categories");
            System.out.println("2. Browse Sub-Categories");
            System.out.println("3. Browse Insurance Policies");
            System.out.println("4. Apply for Insurance Policy");
            System.out.println("5. View My Applications");
            System.out.println("6. View My Policies");
            System.out.println("7. Logout");

            int choice = InputUtil.readInt(
                    scanner, "Enter your choice: ");

            try {

                switch (choice) {

                    case 1:
                        browseCategories();
                        break;

                    case 2:
                        browseSubCategories();
                        break;

                    case 3:
                        browsePolicies();
                        break;

                    case 4:
                        applyForPolicy(customer);
                        break;

                    case 5:
                        viewMyApplications(customer);
                        break;

                    case 6:
                        viewMyPolicies(customer);
                        break;

                    case 7:
                        System.out.println("Logged out successfully.");
                        return;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (IllegalArgumentException
                    | IllegalStateException
                    | SecurityException e) {

                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    // ==========================================
    // BROWSE CATEGORIES
    // ==========================================

    private void browseCategories() {

        System.out.println("\n===== INSURANCE CATEGORIES =====");

        List<Category> categories =
                categoryService.getActiveCategories();

        if (categories.isEmpty()) {

            System.out.println("No categories available.");
            return;
        }

        categories.forEach(System.out::println);
    }

    // ==========================================
    // BROWSE SUB-CATEGORIES
    // ==========================================

    private void browseSubCategories() {

        System.out.println("\n===== INSURANCE SUB-CATEGORIES =====");

        List<Category> categories =
                categoryService.getActiveCategories();

        if (categories.isEmpty()) {

            System.out.println("No categories available.");
            return;
        }

        System.out.println("Available categories:");

        categories.forEach(System.out::println);

        int categoryId = InputUtil.readInt(
                scanner, "Enter category ID: ");

        List<SubCategory> subCategories =
                subCategoryService.getActiveSubCategories(
                        categoryId
                );

        if (subCategories.isEmpty()) {

            System.out.println("No sub-categories available.");
            return;
        }

        subCategories.forEach(System.out::println);
    }

    // ==========================================
    // BROWSE INSURANCE POLICIES
    // ==========================================

    private void browsePolicies() {

        System.out.println("\n===== AVAILABLE INSURANCE POLICIES =====");

        List<InsurancePolicy> policies =
                policyService.getActivePolicies();

        if (policies.isEmpty()) {

            System.out.println("No insurance policies available.");
            return;
        }

        policies.forEach(System.out::println);
    }

    // ==========================================
    // APPLY FOR INSURANCE POLICY
    // ==========================================

    private void applyForPolicy(User customer) {

        System.out.println("\n===== APPLY FOR INSURANCE POLICY =====");

        List<InsurancePolicy> policies =
                policyService.getActivePolicies();

        if (policies.isEmpty()) {

            System.out.println("No insurance policies available.");
            return;
        }

        policies.forEach(System.out::println);

        int policyId = InputUtil.readInt(
                scanner, "Enter policy ID: ");

        InsurancePolicy selectedPolicy =
                policies.stream()
                        .filter(policy ->
                                policy.getPolicyId() == policyId)
                        .findFirst()
                        .orElseThrow(() ->
                                new IllegalArgumentException(
                                        "Policy is not available"));

        System.out.println("\nSelected policy:");

        System.out.println(selectedPolicy);

        String confirmation = InputUtil.readString(
                scanner, "Confirm application? (y/n): ");

        if (!confirmation.equalsIgnoreCase("y")) {

            System.out.println("Application aborted.");
            return;
        }

        PolicyApplication application =
                applicationService.applyForPolicy(
                        customer,
                        policyId
                );

        System.out.println("Application submitted successfully!");

        System.out.println(
                "Application ID: "
                        + application.getApplicationId());

        System.out.println(
                "Status: " + application.getStatus());

        System.out.println(
                "Please wait for administrator approval.");
    }

    // ==========================================
    // VIEW MY APPLICATIONS
    // ==========================================

    private void viewMyApplications(User customer) {

        System.out.println("\n===== MY APPLICATIONS =====");

        List<PolicyApplication> applications =
                applicationService.getMyApplications(customer);

        if (applications.isEmpty()) {

            System.out.println("You have no policy applications.");
            return;
        }

        applications.forEach(System.out::println);

        System.out.println(
                "\nTotal applications: " + applications.size());
    }

    // ==========================================
    // VIEW MY ACTIVE POLICIES
    // ==========================================

    private void viewMyPolicies(User customer) {

        System.out.println("\n===== MY ACTIVE POLICIES =====");

        List<InsurancePolicy> policies =
                applicationService.getMyPolicies(customer);

        if (policies.isEmpty()) {

            System.out.println("You have no active insurance policies.");
            return;
        }

        policies.forEach(System.out::println);

        System.out.println(
                "\nTotal active policies: " + policies.size());
    }
}