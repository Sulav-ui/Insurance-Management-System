package com.insurance.ui;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

import com.insurance.enums.CategoryStatus;
import com.insurance.enums.PolicyStatus;

import com.insurance.model.Category;
import com.insurance.model.SubCategory;
import com.insurance.model.InsurancePolicy;
import com.insurance.model.User;

import com.insurance.service.CategoryService;
import com.insurance.service.SubCategoryService;
import com.insurance.service.PolicyService;

import com.insurance.model.PolicyApplication;
import com.insurance.service.UserService;
import com.insurance.service.PolicyApplicationService;

import com.insurance.util.InputUtil;

public class AdminMenu {

	private final Scanner scanner;
	private final CategoryService categoryService;
	private final SubCategoryService subCategoryService;
	private final PolicyService policyService;
	private final UserService userService;
	private final PolicyApplicationService applicationService;

	public AdminMenu(
	        Scanner scanner,
	        CategoryService categoryService,
	        SubCategoryService subCategoryService,
	        PolicyService policyService,
	        UserService userService,
	        PolicyApplicationService applicationService) {

	    this.scanner = scanner;
	    this.categoryService = categoryService;
	    this.subCategoryService = subCategoryService;
	    this.policyService = policyService;
	    this.userService = userService;
	    this.applicationService = applicationService;
	}

    // ==========================================
    // ADMIN DASHBOARD
    // ==========================================

	public void show(User admin) {

	    while (true) {

	        System.out.println("\n===== ADMIN DASHBOARD =====");
	        System.out.println("Welcome, " + admin.getName());

	        System.out.println("1. Manage Categories");
	        System.out.println("2. Manage Sub-Categories");
	        System.out.println("3. Manage Insurance Policies");
	        System.out.println("4. View Registered Customers");
	        System.out.println("5. View All Applications");
	        System.out.println("6. View Pending Applications");
	        System.out.println("7. Activate Application");
	        System.out.println("8. Cancel Application");
	        System.out.println("9. Logout");

	        int choice = InputUtil.readInt(
	                scanner, "Enter your choice: ");

	        try {

	            switch (choice) {

	                case 1:
	                    manageCategories(admin);
	                    break;

	                case 2:
	                    manageSubCategories(admin);
	                    break;

	                case 3:
	                    managePolicies(admin);
	                    break;

	                case 4:
	                    viewCustomers(admin);
	                    break;

	                case 5:
	                    viewAllApplications(admin);
	                    break;

	                case 6:
	                    viewPendingApplications(admin);
	                    break;

	                case 7:
	                    activateApplication(admin);
	                    break;

	                case 8:
	                    cancelApplication(admin);
	                    break;

	                case 9:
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
    // CATEGORY MANAGEMENT
    // ==========================================

    private void manageCategories(User admin) {

        while (true) {

            System.out.println("\n===== CATEGORY MANAGEMENT =====");

            System.out.println("1. Add Category");
            System.out.println("2. View Categories");
            System.out.println("3. Update Category");
            System.out.println("4. Delete Category");
            System.out.println("5. Back");

            int choice = InputUtil.readInt(
                    scanner, "Enter your choice: ");

            try {

                switch (choice) {

                    case 1:
                        addCategory(admin);
                        break;

                    case 2:
                        viewCategories(admin);
                        break;

                    case 3:
                        updateCategory(admin);
                        break;

                    case 4:
                        deleteCategory(admin);
                        break;

                    case 5:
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

    // Add category
    private void addCategory(User admin) {

        System.out.println("\n===== ADD CATEGORY =====");

        String categoryName = InputUtil.readString(
                scanner, "Enter category name: ");

        String description = InputUtil.readString(
                scanner, "Enter description: ");

        Category category = categoryService.addCategory(
                admin,
                categoryName,
                description
        );

        System.out.println("Category added successfully!");

        System.out.println(
                "Category ID: " + category.getCategoryId());
    }

    // View all categories
    private void viewCategories(User admin) {

        System.out.println("\n===== ALL CATEGORIES =====");

        List<Category> categories =
                categoryService.getAllCategories(admin);

        if (categories.isEmpty()) {

            System.out.println("No categories found.");
            return;
        }

        categories.forEach(System.out::println);
    }

    // Update category
    private void updateCategory(User admin) {

        System.out.println("\n===== UPDATE CATEGORY =====");

        if (categoryService.getAllCategories(admin).isEmpty()) {

            System.out.println("No categories available.");
            return;
        }

        viewCategories(admin);

        int categoryId = InputUtil.readInt(
                scanner, "Enter category ID: ");

        categoryService.getCategoryById(categoryId);

        String categoryName = InputUtil.readString(
                scanner, "Enter new category name: ");

        String description = InputUtil.readString(
                scanner, "Enter new description: ");

        CategoryStatus status = readCategoryStatus();

        Category updatedCategory =
                categoryService.updateCategory(
                        admin,
                        categoryId,
                        categoryName,
                        description,
                        status
                );

        System.out.println("Category updated successfully!");

        System.out.println(updatedCategory);
    }

    // Delete category
    private void deleteCategory(User admin) {

        System.out.println("\n===== DELETE CATEGORY =====");

        if (categoryService.getAllCategories(admin).isEmpty()) {

            System.out.println("No categories available.");
            return;
        }

        viewCategories(admin);

        int categoryId = InputUtil.readInt(
                scanner, "Enter category ID: ");

        String confirmation = InputUtil.readString(
                scanner, "Confirm deletion? (y/n): ");

        if (!confirmation.equalsIgnoreCase("y")) {

            System.out.println("Deletion cancelled.");
            return;
        }

        categoryService.deleteCategory(admin, categoryId);

        System.out.println("Category deleted successfully!");
    }

    // ==========================================
    // SUB-CATEGORY MANAGEMENT
    // ==========================================

    private void manageSubCategories(User admin) {

        while (true) {

            System.out.println(
                    "\n===== SUB-CATEGORY MANAGEMENT =====");

            System.out.println("1. Add Sub-Category");
            System.out.println("2. View Sub-Categories");
            System.out.println("3. Update Sub-Category");
            System.out.println("4. Delete Sub-Category");
            System.out.println("5. Back");

            int choice = InputUtil.readInt(
                    scanner, "Enter your choice: ");

            try {

                switch (choice) {

                    case 1:
                        addSubCategory(admin);
                        break;

                    case 2:
                        viewSubCategories(admin);
                        break;

                    case 3:
                        updateSubCategory(admin);
                        break;

                    case 4:
                        deleteSubCategory(admin);
                        break;

                    case 5:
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

    // Add sub-category
    private void addSubCategory(User admin) {

        System.out.println("\n===== ADD SUB-CATEGORY =====");

        List<Category> activeCategories =
                categoryService.getActiveCategories();

        if (activeCategories.isEmpty()) {

            System.out.println(
                    "Please create an active category first.");
            return;
        }

        System.out.println("\nAvailable parent categories:");

        activeCategories.forEach(System.out::println);

        int categoryId = InputUtil.readInt(
                scanner, "Enter parent category ID: ");

        String subCategoryName = InputUtil.readString(
                scanner, "Enter sub-category name: ");

        String description = InputUtil.readString(
                scanner, "Enter description: ");

        SubCategory subCategory =
                subCategoryService.addSubCategory(
                        admin,
                        categoryId,
                        subCategoryName,
                        description
                );

        System.out.println("Sub-category added successfully!");

        System.out.println(
                "Sub-category ID: "
                        + subCategory.getSubCategoryId());
    }

    // View all sub-categories
    private void viewSubCategories(User admin) {

        System.out.println("\n===== ALL SUB-CATEGORIES =====");

        List<SubCategory> subCategories =
                subCategoryService.getAllSubCategories(admin);

        if (subCategories.isEmpty()) {

            System.out.println("No sub-categories found.");
            return;
        }

        subCategories.forEach(System.out::println);
    }

    // Update sub-category
    private void updateSubCategory(User admin) {

        System.out.println("\n===== UPDATE SUB-CATEGORY =====");

        if (subCategoryService
                .getAllSubCategories(admin).isEmpty()) {

            System.out.println("No sub-categories available.");
            return;
        }

        List<Category> activeCategories =
                categoryService.getActiveCategories();

        if (activeCategories.isEmpty()) {

            System.out.println("No active parent categories.");
            return;
        }

        viewSubCategories(admin);

        int subCategoryId = InputUtil.readInt(
                scanner, "Enter sub-category ID: ");

        subCategoryService.getSubCategoryById(subCategoryId);

        System.out.println("\nAvailable parent categories:");

        activeCategories.forEach(System.out::println);

        int categoryId = InputUtil.readInt(
                scanner, "Enter parent category ID: ");

        String subCategoryName = InputUtil.readString(
                scanner, "Enter new sub-category name: ");

        String description = InputUtil.readString(
                scanner, "Enter new description: ");

        CategoryStatus status = readCategoryStatus();

        SubCategory updatedSubCategory =
                subCategoryService.updateSubCategory(
                        admin,
                        subCategoryId,
                        categoryId,
                        subCategoryName,
                        description,
                        status
                );

        System.out.println("Sub-category updated successfully!");

        System.out.println(updatedSubCategory);
    }

    // Delete sub-category
    private void deleteSubCategory(User admin) {

        System.out.println("\n===== DELETE SUB-CATEGORY =====");

        if (subCategoryService
                .getAllSubCategories(admin).isEmpty()) {

            System.out.println("No sub-categories available.");
            return;
        }

        viewSubCategories(admin);

        int subCategoryId = InputUtil.readInt(
                scanner, "Enter sub-category ID: ");

        String confirmation = InputUtil.readString(
                scanner, "Confirm deletion? (y/n): ");

        if (!confirmation.equalsIgnoreCase("y")) {

            System.out.println("Deletion cancelled.");
            return;
        }

        subCategoryService.deleteSubCategory(
                admin,
                subCategoryId
        );

        System.out.println("Sub-category deleted successfully!");
    }

    // ==========================================
    // INSURANCE POLICY MANAGEMENT
    // ==========================================

    private void managePolicies(User admin) {

        while (true) {

            System.out.println("\n===== POLICY MANAGEMENT =====");

            System.out.println("1. Add Insurance Policy");
            System.out.println("2. View Insurance Policies");
            System.out.println("3. Update Insurance Policy");
            System.out.println("4. Delete Insurance Policy");
            System.out.println("5. Back");

            int choice = InputUtil.readInt(
                    scanner, "Enter your choice: ");

            try {

                switch (choice) {

                    case 1:
                        addPolicy(admin);
                        break;

                    case 2:
                        viewPolicies(admin);
                        break;

                    case 3:
                        updatePolicy(admin);
                        break;

                    case 4:
                        deletePolicy(admin);
                        break;

                    case 5:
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

    // Add insurance policy
    private void addPolicy(User admin) {

        System.out.println("\n===== ADD INSURANCE POLICY =====");

        List<SubCategory> activeSubCategories =
                getAvailableSubCategories();

        if (activeSubCategories.isEmpty()) {

            System.out.println(
                    "Please create an active sub-category first.");
            return;
        }

        System.out.println("\nAvailable sub-categories:");

        activeSubCategories.forEach(System.out::println);

        int subCategoryId = InputUtil.readInt(
                scanner, "Enter sub-category ID: ");

        String policyName = InputUtil.readString(
                scanner, "Enter policy name: ");

        String description = InputUtil.readString(
                scanner, "Enter description: ");

        BigDecimal premium = InputUtil.readBigDecimal(
                scanner, "Enter premium amount: ");

        BigDecimal coverageAmount = InputUtil.readBigDecimal(
                scanner, "Enter coverage amount: ");

        int duration = InputUtil.readInt(
                scanner, "Enter duration in months: ");

        InsurancePolicy policy = policyService.addPolicy(
                admin,
                subCategoryId,
                policyName,
                description,
                premium,
                coverageAmount,
                duration
        );

        System.out.println("Policy added successfully!");

        System.out.println(
                "Policy ID: " + policy.getPolicyId());
    }

    // View all insurance policies
    private void viewPolicies(User admin) {

        System.out.println("\n===== ALL INSURANCE POLICIES =====");

        List<InsurancePolicy> policies =
                policyService.getAllPolicies(admin);

        if (policies.isEmpty()) {

            System.out.println("No policies found.");
            return;
        }

        policies.forEach(System.out::println);
    }

    // Update insurance policy
    private void updatePolicy(User admin) {

        System.out.println("\n===== UPDATE INSURANCE POLICY =====");

        if (policyService.getAllPolicies(admin).isEmpty()) {

            System.out.println("No policies available.");
            return;
        }

        List<SubCategory> activeSubCategories =
                getAvailableSubCategories();

        if (activeSubCategories.isEmpty()) {

            System.out.println(
                    "No active sub-categories available.");
            return;
        }

        viewPolicies(admin);

        int policyId = InputUtil.readInt(
                scanner, "Enter policy ID: ");

        policyService.getPolicyById(policyId);

        System.out.println("\nAvailable sub-categories:");

        activeSubCategories.forEach(System.out::println);

        int subCategoryId = InputUtil.readInt(
                scanner, "Enter sub-category ID: ");

        String policyName = InputUtil.readString(
                scanner, "Enter new policy name: ");

        String description = InputUtil.readString(
                scanner, "Enter new description: ");

        BigDecimal premium = InputUtil.readBigDecimal(
                scanner, "Enter new premium amount: ");

        BigDecimal coverageAmount = InputUtil.readBigDecimal(
                scanner, "Enter new coverage amount: ");

        int duration = InputUtil.readInt(
                scanner, "Enter new duration in months: ");

        PolicyStatus status = readPolicyStatus();

        InsurancePolicy updatedPolicy =
                policyService.updatePolicy(
                        admin,
                        policyId,
                        subCategoryId,
                        policyName,
                        description,
                        premium,
                        coverageAmount,
                        duration,
                        status
                );

        System.out.println("Policy updated successfully!");

        System.out.println(updatedPolicy);
    }

    // Delete insurance policy
    private void deletePolicy(User admin) {

        System.out.println("\n===== DELETE INSURANCE POLICY =====");

        if (policyService.getAllPolicies(admin).isEmpty()) {

            System.out.println("No policies available.");
            return;
        }

        viewPolicies(admin);

        int policyId = InputUtil.readInt(
                scanner, "Enter policy ID: ");

        String confirmation = InputUtil.readString(
                scanner, "Confirm deletion? (y/n): ");

        if (!confirmation.equalsIgnoreCase("y")) {

            System.out.println("Deletion cancelled.");
            return;
        }

        policyService.deletePolicy(admin, policyId);

        System.out.println("Policy deleted successfully!");
    }

    // ==========================================
    // COMMON HELPER METHODS
    // ==========================================

    // Read category or sub-category status
    private CategoryStatus readCategoryStatus() {

        while (true) {

            System.out.println("1. ACTIVE");
            System.out.println("2. INACTIVE");

            int choice = InputUtil.readInt(
                    scanner, "Select status: ");

            switch (choice) {

                case 1:
                    return CategoryStatus.ACTIVE;

                case 2:
                    return CategoryStatus.INACTIVE;

                default:
                    System.out.println("Invalid status.");
            }
        }
    }

    // Read insurance policy status
    private PolicyStatus readPolicyStatus() {

        while (true) {

            System.out.println("1. ACTIVE");
            System.out.println("2. INACTIVE");

            int choice = InputUtil.readInt(
                    scanner, "Select status: ");

            switch (choice) {

                case 1:
                    return PolicyStatus.ACTIVE;

                case 2:
                    return PolicyStatus.INACTIVE;

                default:
                    System.out.println("Invalid status.");
            }
        }
    }

    // Retrieve active sub-categories
    // belonging to active parent categories
    private List<SubCategory> getAvailableSubCategories() {

        return categoryService.getActiveCategories()
                .stream()
                .flatMap(category ->
                        subCategoryService.getActiveSubCategories(
                                category.getCategoryId()
                        ).stream()
                )
                .toList();
    }
    
    
    private void viewCustomers(User admin) {

        System.out.println("\n===== REGISTERED CUSTOMERS =====");

        List<User> customers =
                userService.getAllCustomers(admin);

        if (customers.isEmpty()) {

            System.out.println("No registered customers found.");
            return;
        }

        customers.forEach(System.out::println);

        System.out.println(
                "\nTotal customers: " + customers.size());
    }
    
    private void viewAllApplications(User admin) {

        System.out.println("\n===== ALL POLICY APPLICATIONS =====");

        List<PolicyApplication> applications =
                applicationService.getAllApplications(admin);

        if (applications.isEmpty()) {

            System.out.println("No applications found.");
            return;
        }

        applications.forEach(System.out::println);

        System.out.println(
                "\nTotal applications: " + applications.size());
    }
    
    private void viewPendingApplications(User admin) {

        System.out.println("\n===== PENDING APPLICATIONS =====");

        List<PolicyApplication> applications =
                applicationService.getPendingApplications(admin);

        if (applications.isEmpty()) {

            System.out.println("No pending applications found.");
            return;
        }

        applications.forEach(System.out::println);

        System.out.println(
                "\nTotal pending applications: "
                        + applications.size());
    }
    
    private void activateApplication(User admin) {

        System.out.println("\n===== ACTIVATE APPLICATION =====");

        List<PolicyApplication> pendingApplications =
                applicationService.getPendingApplications(admin);

        if (pendingApplications.isEmpty()) {

            System.out.println("No pending applications available.");
            return;
        }

        pendingApplications.forEach(System.out::println);

        int applicationId = InputUtil.readInt(
                scanner, "Enter application ID: ");

        String confirmation = InputUtil.readString(
                scanner, "Confirm activation? (y/n): ");

        if (!confirmation.equalsIgnoreCase("y")) {

            System.out.println("Activation aborted.");
            return;
        }

        PolicyApplication application =
                applicationService.activateApplication(
                        admin,
                        applicationId
                );

        System.out.println("Application activated successfully!");

        System.out.println(application);
    }
    
    private void cancelApplication(User admin) {

        System.out.println("\n===== CANCEL APPLICATION =====");

        List<PolicyApplication> applications =
                applicationService.getAllApplications(admin);

        if (applications.isEmpty()) {

            System.out.println("No applications available.");
            return;
        }

        applications.forEach(System.out::println);

        int applicationId = InputUtil.readInt(
                scanner, "Enter application ID: ");

        String confirmation = InputUtil.readString(
                scanner, "Confirm cancellation? (y/n): ");

        if (!confirmation.equalsIgnoreCase("y")) {

            System.out.println("Cancellation aborted.");
            return;
        }

        PolicyApplication application =
                applicationService.cancelApplication(
                        admin,
                        applicationId
                );

        System.out.println("Application cancelled successfully!");

        System.out.println(application);
    }
}