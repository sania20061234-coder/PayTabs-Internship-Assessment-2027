Java Banking System – Proof of Concept (POC)

PayTabs Internship Technical Assessment 2027

1. Project Overview

The Java Banking System is a Spring Boot-based banking application developed as part of the PayTabs Internship Technical Assessment 2027.

The application demonstrates essential banking operations, transaction processing, customer and administrator access, account balance management, and security mechanisms for handling sensitive card information.

The project provides a web-based interface for customers to perform banking operations and an administrator dashboard to monitor transactions.

2. Project Objectives

- Develop a functional banking application using Java and Spring Boot.
- Implement customer and administrator authentication.
- Support account top-up and withdrawal operations.
- Validate transaction requests before processing.
- Maintain account balances and transaction records.
- Apply encryption and hashing techniques to protect sensitive information.
- Demonstrate a layered application architecture using controllers, services, repositories and entities.

3. Technology Stack

Technology Purpose
Java 25 Application development
Spring Boot 4.0.10 Backend application framework
Spring MVC Web request handling
Spring Security Authentication and authorization
Spring Data JPA Database operations
Hibernate ORM and entity management
H2 Database In-memory relational database
Maven Dependency management and build
Thymeleaf Server-side HTML rendering
HTML User interface

4. Key Features

4.1 Authentication and Authorization

- Separate Customer and Admin login.
- Spring Security-based form authentication.
- Role-based access control.
- BCrypt password encoding for application login credentials.
- Separate customer and administrator dashboards.

  4.2 Customer Banking Operations

- View account balance.
- Top up account balance.
- Withdraw funds.
- View customer transaction history.
- Receive transaction success or failure messages.

  4.3 Administrator Operations

- Access the administrator dashboard.
- View transaction records.
- Monitor transaction status and details.

  4.4 Transaction Processing

- Card number validation.
- PIN verification.
- Transaction type validation.
- Positive amount validation.
- Insufficient balance checking.
- Successful transaction recording.
- Updated account balance returned after processing.

Supported transaction types:

- topup
- withdraw

5. Security Implementation

Security is an important part of the application.

5.1 Card Number Encryption

Card numbers are encrypted using AES-256-GCM.

- Uses AES encryption with GCM authentication.
- Generates a random 12-byte initialization vector.
- Stores the encrypted card number in the database.
- Uses Base64 encoding for the encrypted output.

  5.2 Card Number Lookup

HMAC-SHA256 is used to generate a keyed hash of the card number for database lookup without using the plaintext card number as the database identifier.

5.3 PIN Protection

- PIN values are hashed using SHA-256.
- The application compares the computed hash with the stored PIN hash during verification.

  5.4 Login Security

- Spring Security manages authentication.
- BCrypt is used for encoding login passwords.
- Role-based restrictions protect customer and administrator dashboard routes.

Note: This project is a proof of concept for assessment and demonstration purposes. It is not intended for production banking or real payment processing.

6. Application Architecture

The application follows a layered architecture.

             User Interface
           (HTML / Thymeleaf)
                    |
                    v
              Controllers
                    |
                    v
               Services
                    |
          -------------------
          |                 |
          v                 v
     Repositories     Security Services
          |                 |
          v                 v
       H2 Database     Encryption / Hashing

Layer Description

Controller Layer

- Handles incoming HTTP requests.
- Manages login, dashboard and transaction-related routes.
- Connects the user interface with the service layer.

Service Layer

- Contains banking and transaction business logic.
- Validates transaction requests.
- Updates account balances.
- Records successful transactions.
- Performs card encryption and PIN hashing operations.

Repository Layer

- Uses Spring Data JPA.
- Handles card and transaction database operations.

Model and Entity Layer

- Represents transaction requests, cards and transaction records.
- Defines the database entities used by the application.

7. Project Structure

banking-system/
│
├── src/
│ ├── main/
│ │ ├── java/
│ │ │ └── com/paytabs/banking_system/
│ │ │ ├── BankingSystemApplication.java
│ │ │ │
│ │ │ ├── config/
│ │ │ │ └── SecurityConfig.java
│ │ │ │
│ │ │ ├── controller/
│ │ │ │ ├── DashboardController.java
│ │ │ │ ├── HomeController.java
│ │ │ │ ├── ProcessController.java
│ │ │ │ └── TransactionController.java
│ │ │ │
│ │ │ ├── model/
│ │ │ │ ├── Card.java
│ │ │ │ ├── CardEntity.java
│ │ │ │ ├── Transaction.java
│ │ │ │ ├── TransactionEntity.java
│ │ │ │ └── TransactionRequest.java
│ │ │ │
│ │ │ ├── repository/
│ │ │ │ ├── CardRepository.java
│ │ │ │ └── TransactionRepository.java
│ │ │ │
│ │ │ └── service/
│ │ │ ├── CardEncryptionService.java
│ │ │ └── TransactionService.java
│ │ │
│ │ └── resources/
│ │ ├── templates/
│ │ └── application.properties
│ │
│ └── test/
│
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md

8. Database Design

The application uses an H2 in-memory relational database.

Cards Table

Stores card-related information:

- Card number hash (primary identifier).
- Encrypted card number.
- Customer username.
- PIN hash.
- Account balance.

Transactions Table

Stores transaction information:

- Transaction ID.
- Customer username.
- Masked card number.
- Transaction type.
- Transaction amount.
- Transaction status.
- Transaction message.

The database schema is generated through JPA/Hibernate configuration.

Database note: The configured H2 database is in-memory (jdbc:h2:mem:paytabsdb). Data is not intended to persist after the application stops.

9. Transaction Processing Workflow

1. Customer submits a transaction request.
1. The application checks the required fields.
1. The transaction amount and type are validated.
1. The card number is checked against the supported card range.
1. The card lookup hash is generated.
1. The card record is retrieved from the database.
1. The submitted PIN is hashed and verified.
1. The application checks the available balance for withdrawals.
1. The account balance is updated.
1. A successful transaction record is saved.
1. The application returns the transaction status and updated balance.

If validation fails, the application returns a declined response with an appropriate message.

10. API Endpoints

HTTP Method Endpoint Description
GET / Application welcome endpoint
GET /login Login page
GET /dashboard Redirects users according to their role
GET /customer/dashboard Customer dashboard
POST /customer/topup Customer account top-up
POST /customer/withdraw Customer withdrawal
GET /admin/dashboard Administrator dashboard
POST /transaction Transaction validation and processing
POST /process Transaction processing

Sample Transaction Request

Endpoint: POST /transaction

Request Body:

{
"card_number": "4111111111111111",
"pin": "1234",
"amount": 500,
"type": "topup"
}

Sample Successful Response

{
"status": "SUCCESS",
"message": "Transaction completed successfully",
"balance": 10500.0,
"transactionId": 1
}

The response above illustrates a top-up of 500 against the seeded initial balance of 10,000, assuming the initial test data is unchanged.

Sample Declined Response

{
"status": "DECLINED",
"message": "Insufficient balance"
}

11. Prerequisites

- Java Development Kit (JDK) 25.
- Git.
- Windows, Linux or macOS.
- Maven Wrapper included in the project.

12. Installation and Execution

Step 1: Clone the Repository

git clone https://github.com/sania20061234-coder/PayTabs-Internship-Assessment-2027.git

Step 2: Navigate to the Project

cd PayTabs-Internship-Assessment-2027/banking-system

Step 3: Configure the Encryption Secret

The application requires an environment variable named CARD_ENCRYPTION_SECRET containing at least 32 characters.

Windows PowerShell:

$env:CARD_ENCRYPTION_SECRET = "ReplaceWithYourOwnLongSecretValue123456"

Linux/macOS:

export CARD_ENCRYPTION_SECRET="ReplaceWithYourOwnLongSecretValue123456"

Use a private secret value. Do not commit real secrets to GitHub.

Step 4: Run the Application

Windows:

.\mvnw.cmd spring-boot:run

Linux/macOS:

./mvnw spring-boot:run

Step 5: Open the Application

http://localhost:8080

13. Demonstration Test Data

The application initializes a demonstration customer card if it does not already exist.

Field Demonstration Value
Customer username customer
Customer password customer123
Admin username admin
Admin password admin123
Test card number 4111111111111111
Test card PIN 1234
Initial card balance 10000

These credentials are hardcoded demonstration credentials in the current proof of concept. They must be replaced with secure credential management before any production use.

14. Validation and Error Handling

The application handles several transaction validation scenarios:

- Missing card number.
- Missing PIN.
- Invalid card.
- Invalid PIN.
- Unsupported card range.
- Invalid transaction type.
- Zero or negative transaction amount.
- Insufficient account balance.

Declined transactions return a status and explanatory message.

15. Limitations and Future Enhancements

The current implementation is a proof of concept. Possible future improvements include:

- Persistent database integration.
- Stronger PIN hashing using a dedicated password-hashing algorithm.
- Externalized secrets and secure key management.
- More comprehensive automated unit and integration tests.
- Improved transaction audit logging.
- Enhanced API validation and exception handling.
- Additional transaction types and account management features.
- Production-grade authentication and authorization controls.

16. Conclusion

The Java Banking System demonstrates the development of a basic banking application using Java and Spring Boot.

It brings together web development, authentication, role-based access, transaction processing, database operations, card encryption and PIN verification in a structured application.

This project was developed as part of the PayTabs Internship Technical Assessment 2027.

⸻

Project: Java Banking System – Proof of Concept
Assessment: PayTabs Internship Technical Assessment 2027
Repository: PayTabs Internship Assessment 2027
