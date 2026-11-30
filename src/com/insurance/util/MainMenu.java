package com.insurance.util;

import java.util.Scanner;

import com.insurance.enums.Role;
import com.insurance.model.User;
import com.insurance.service.UserService;
import com.insurance.ui.AdminMenu;
import com.insurance.ui.CustomerMenu;

public class MainMenu {

    private final Scanner scanner;
    private final UserService userService;
    private final AdminMenu adminMenu;
    private final CustomerMenu customerMenu;

    // Constructor-based dependency injection
    public MainMenu(
            Scanner scanner,
            UserService userService,
            AdminMenu adminMenu,
            CustomerMenu customerMenu) {

        this.scanner = scanner;
        this.userService = userService;
        this.adminMenu = adminMenu;
        this.customerMenu = customerMenu;
    }

    // ==========================================
    // MAIN MENU
    // ==========================================

    public void start() {

        while (true) {

            System.out.println("\n=====================================");
            System.out.println("     INSURANCE MANAGEMENT SYSTEM");
            System.out.println("=====================================");

            System.out.println("1. Login");
            System.out.println("2. Register as Customer");
            System.out.println("3. Exit");

            int choice = InputUtil.readInt(
                    scanner, "Enter your choice: ");

            switch (choice) {

                case 1:
                    login();
                    break;

                case 2:
                    registerCustomer();
                    break;

                case 3:
                    System.out.println("Thank you for using our system.");
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    // ==========================================
    // CUSTOMER REGISTRATION
    // ==========================================

    private void registerCustomer() {

        System.out.println("\n===== CUSTOMER REGISTRATION =====");

        String name = InputUtil.readString(
                scanner, "Enter name: ");

        String email = InputUtil.readString(
                scanner, "Enter email: ");

        String phone = InputUtil.readString(
                scanner, "Enter phone number: ");

        String username = InputUtil.readString(
                scanner, "Enter username: ");

        String password = InputUtil.readPassword(
                scanner, "Enter password: ");

        try {

            User customer = userService.registerCustomer(
                    name,
                    email,
                    phone,
                    username,
                    password
            );

            System.out.println("\nRegistration successful!");

            System.out.println(
                    "Customer ID: " + customer.getUserId());

        } catch (IllegalArgumentException e) {

            System.out.println(
                    "Registration failed: " + e.getMessage());
        }
    }

    // ==========================================
    // LOGIN
    // ==========================================

    private void login() {

        System.out.println("\n===== LOGIN =====");

        String username = InputUtil.readString(
                scanner, "Enter username: ");

        String password = InputUtil.readPassword(
                scanner, "Enter password: ");

        try {

            User loggedInUser =
                    userService.login(username, password);

            System.out.println("\nLogin successful!");

            System.out.println(
                    "Welcome, " + loggedInUser.getName());

            if (loggedInUser.getRole() == Role.ADMIN) {

                adminMenu.show(loggedInUser);

            } else if (loggedInUser.getRole() == Role.CUSTOMER) {

                customerMenu.show(loggedInUser);
            }

        } catch (IllegalArgumentException
                | IllegalStateException e) {

            System.out.println(
                    "Login failed: " + e.getMessage());
        }
    }
}