# ATM Banking System with Fraud Detection

## Project Description
ATM Banking System with Fraud Detection is a Java-based application developed using Spring Boot. It simulates basic ATM operations and uses rule-based fraud detection logic to identify suspicious withdrawal transactions.

## Technologies Used
- Java
- Spring Boot
- Spring Web
- REST APIs
- Maven

## Features
- Check Account Balance
- ATM PIN Authentication
- Cash Withdrawal
- Cash Deposit
- Account Lock After 3 Failed PIN Attempts
- Rule-Based Fraud Score Calculation
- Large Withdrawal Detection
- Transaction History Management

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/atm/balance` | Check account balance |
| POST | `/atm/withdraw/{amount}/{pin}` | Withdraw money |
| POST | `/atm/deposit/{amount}` | Deposit money |
| GET | `/atm/transactions` | View transaction history |

## How to Run the Project

1. Clone the GitHub repository.
2. Open the project in IntelliJ IDEA or Eclipse.
3. Run `BankGuardAiApplication.java`.
4. The application starts on port `9090`.

## Base URL
`http://localhost:9090`

## Project Objective
The objective of this project is to understand Spring Boot REST APIs, ATM transaction processing, PIN authentication, and basic rule-based fraud detection.

## Author
Shalini Shrivastav