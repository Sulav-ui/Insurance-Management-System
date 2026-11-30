# Insurance Management System

## Project Overview

A console-based Core Java application for managing insurance categories, sub-categories, policies, customers, and policy applications. The system supports two roles: Admin and Customer.

## Features

### Admin Module
- Administrator login and role-based authorization
- Add, view, update, and delete categories, sub-categories, and insurance policies
- View registered customers and policy applications
- Activate and cancel policy applications

### Customer Module
- Customer registration, login, and logout
- Browse insurance categories, sub-categories, and available policies
- Apply for insurance policies
- View submitted applications and active policies

### Security and Validation
- Password hashing using PBKDF2 with HMAC-SHA256 and random salts
- Role-based access control and customer-specific data access
- Email, phone, and password validation
- Duplicate record prevention
- Positive premium, coverage, and duration validation
- Custom exceptions and referential integrity checks

## Technologies Used

Java 17, Eclipse IDE, ArrayList, Java Collections Framework, Streams API, Lambda Expressions, Optional, BigDecimal, LocalDate, Scanner, Git and GitHub.

## Application Architecture

| Layer | Responsibility |
|---|---|
| Model | Domain entities |
| Repository | In-memory storage and retrieval |
| Service | Business logic and authorization |
| Exception | Custom exception handling |
| Utility | Input handling, validation, password hashing and ID generation |
| UI | Admin and customer console menus |
| Main | Application initialization |

## Project Structure

```text
InsuranceManagementSystem/
├── src/
│   └── com/insurance/
│       ├── main/
│       ├── model/
│       ├── enums/
│       ├── repository/
│       ├── service/
│       ├── exception/
│       ├── util/
│       └── ui/
├── README.md
└── .gitignore
```

## Core Java Concepts Demonstrated

- Object-oriented programming, encapsulation, inheritance, polymorphism and abstraction
- Collections and generics
- Exception handling
- Constructor-based dependency injection
- Streams and lambda expressions
- Enums, regular expressions and Java Date and Time API

## Entity Relationships

- One Category can contain multiple SubCategories.
- One SubCategory can contain multiple InsurancePolicies.
- One Customer can submit multiple PolicyApplications.
- One InsurancePolicy can receive multiple PolicyApplications.

## Policy Application Workflow

1. Administrator creates a category, sub-category and insurance policy.
2. Customer registers and logs in.
3. Customer browses available policies and submits an application.
4. The application is created with PENDING status.
5. Administrator activates or cancels the application.
6. Customer views activated policies under My Policies.

## Business Rules

- Categories and policies must have valid names.
- Sub-categories must belong to existing categories.
- Policies must belong to existing sub-categories.
- Premium, coverage and duration must be greater than zero.
- Customers can only apply for available active policies.
- Duplicate pending or active applications are prevented.
- Only administrators can activate or cancel applications.
- Customers can only view their own applications and policies.
- Records with dependent entities cannot be deleted.

## How to Run

1. Install JDK 17 or later.
2. Clone or download the repository.
3. Import the project into Eclipse IDE.
4. Open `com.insurance.main.InsuranceManagementApplication`.
5. Right-click and select **Run As → Java Application**.
6. Follow the console menu instructions.

The administrator account is initialized in the main application class. Any bundled administrator credentials are for local demonstration only and must not be reused in production.

## Testing

Manual testing scenarios cover authentication, registration, admin and customer workflows, category and policy management, application activation and cancellation, duplicate prevention, invalid input handling, customer data isolation and unauthorized operations.

## Data Storage and Limitations

The application uses ArrayList-based repositories for in-memory storage. No external database or file-based persistence is required. All records reset when the program terminates. Policy acquisition is simulated through administrator activation; no actual payments are processed. Automatic policy expiration is not implemented. This is an academic demonstration, not a production-ready insurance platform.

## Future Enhancements

- JDBC and MySQL integration
- Web-based user interface
- Spring Boot REST API integration
- Payment processing
- Policy renewal and expiration management
- Email and SMS notifications
- Reporting and analytics

## Author

Sulav Khatri

Developed as a Core Java project to demonstrate object-oriented programming, layered architecture, business logic implementation and application security fundamentals.
