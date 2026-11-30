# PayTabs Transaction Processing Engine

## Project Overview

A Go-based banking transaction processing engine developed for the PayTabs Internship Assessment 2027.

## Technologies Used

- Go
- REST API
- SHA-256 PIN Hashing
- In-memory HashMap
- JSON

## Features

- Card validation
- Secure PIN verification
- SHA-256 PIN hashing
- Withdraw transactions
- Top-up transactions
- Balance enquiry
- Transaction history
- Insufficient balance validation
- Blocked card validation

## Test Card

Card Number: 4000000000000001
PIN: 1234
Initial Balance: 1000
Status: ACTIVE

## API Endpoints

### 1. Process Transaction

POST /api/transaction

### 2. Check Balance

GET /api/card/balance/{cardNumber}

### 3. Transaction History

GET /api/card/transactions/{cardNumber}

## How to Run

1. Install Go.
2. Open the project folder in VS Code.
3. Run:

go mod tidy

4. Start the server:

go run .

Server URL: http://localhost:8080

## Security

- PIN is stored as a SHA-256 hash.
- Plaintext PIN is not stored in the card record.
- Transaction validation is performed before balance updates.

## Database

In-memory HashMap storage is used.
