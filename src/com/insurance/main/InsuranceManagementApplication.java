package com.insurance.main;

import java.util.Scanner;

import com.insurance.repository.UserRepository;
import com.insurance.repository.CategoryRepository;
import com.insurance.repository.SubCategoryRepository;
import com.insurance.repository.PolicyRepository;
import com.insurance.repository.PolicyApplicationRepository;

import com.insurance.service.UserService;
import com.insurance.service.CategoryService;
import com.insurance.service.SubCategoryService;
import com.insurance.service.PolicyService;
import com.insurance.service.PolicyApplicationService;

import com.insurance.ui.AdminMenu;
import com.insurance.ui.CustomerMenu;
import com.insurance.util.MainMenu;

public class InsuranceManagementApplication {

    public static void main(String[] args) {

        // ==========================================
        // INITIALIZE REPOSITORIES
        // ==========================================

        UserRepository userRepository =
                new UserRepository();

        CategoryRepository categoryRepository =
                new CategoryRepository();

        SubCategoryRepository subCategoryRepository =
                new SubCategoryRepository();

        PolicyRepository policyRepository =
                new PolicyRepository();

        PolicyApplicationRepository applicationRepository =
                new PolicyApplicationRepository();

        // ==========================================
        // INITIALIZE SERVICES
        // ==========================================

        UserService userService =
                new UserService(userRepository);

        CategoryService categoryService =
                new CategoryService(
                        categoryRepository,
                        subCategoryRepository
                );

        SubCategoryService subCategoryService =
                new SubCategoryService(
                        categoryRepository,
                        subCategoryRepository,
                        policyRepository
                );

        PolicyService policyService =
                new PolicyService(
                        categoryRepository,
                        subCategoryRepository,
                        policyRepository,
                        applicationRepository
                );

        PolicyApplicationService applicationService =
                new PolicyApplicationService(
                        applicationRepository,
                        policyService
                );

        // ==========================================
        // INITIALIZE DEFAULT ADMIN
        // ==========================================

        userService.initializeAdmin("Admin@123");

        // ==========================================
        // INITIALIZE MENUS
        // ==========================================

        try (Scanner scanner = new Scanner(System.in)) {

            AdminMenu adminMenu = new AdminMenu(
                    scanner,
                    categoryService,
                    subCategoryService,
                    policyService,
                    userService,
                    applicationService
            );

            CustomerMenu customerMenu = new CustomerMenu(
                    scanner,
                    categoryService,
                    subCategoryService,
                    policyService,
                    applicationService
            );

            MainMenu mainMenu = new MainMenu(
                    scanner,
                    userService,
                    adminMenu,
                    customerMenu
            );

            mainMenu.start();
        }
    }
}