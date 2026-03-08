# Smart Banking System - System Test Cases

This document outlines the systematic test cases executed to verify the functionality, business logic correctness, and boundary constraints of the Smart Banking System.

## 1. Functional Test Cases

| Test ID | Module | Scenario | Input Data | Expected Output | Pass/Fail |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **TC-01** | **Account Creation** | Create a new Savings Account successfully | Name: "John Doe", Initial Deposit: $1000 | System assigns a unique A/C number (e.g., 1001) and sets the initial balance to $1000. | ✅ Pass |
| **TC-02** | **Account Creation** | Attempt to create an account with less than the minimum deposit | Name: "Jane Doe", Initial Deposit: $300 | System rejects creation: "Failed! A minimum of $500 is required..." | ✅ Pass |
| **TC-03** | **Deposit Operation** | Deposit a valid amount into an existing account | Deposit Amount: $500 | System adds $500 to the balance and confirms: "Deposited: $500 | New Balance: $1500" | ✅ Pass |
| **TC-04** | **Deposit Operation** | Deposit a negative or zero amount | Deposit Amount: -$100 (or $0) | System rejects the deposit: "Invalid deposit amount. Must be greater than zero." | ✅ Pass |
| **TC-05** | **Withdraw Operation** | Withdraw an amount while maintaining the minimum $500 balance | Withdraw Amount: $200 (from $1500 bal) | System deducts $200 and confirms: "Withdrew: $200 | New Balance: $1300" | ✅ Pass |
| **TC-06** | **Withdraw Operation** | Attempt to withdraw an amount that breaks the minimum balance rule | Withdraw Amount: $1000 (from $1300 bal) | System throws `InsufficientBalanceException`: "Insufficient Balance! Minimum balance of $500.0 must be maintained." | ✅ Pass |
| **TC-07** | **Withdraw Operation** | Attempt to withdraw a negative or zero amount | Withdraw Amount: -$50 | System rejects withdrawal: "Invalid withdrawal amount. Must be greater than zero." | ✅ Pass |

## 2. Integration & UI Test Cases

| Test ID | Module | Scenario | Input Data | Expected Output | Pass/Fail |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **TC-08** | **Search/View** | View Account Details of a valid account | A/C No: 1001 | System displays Account Number, Name, Account Type (Savings), and Current Balance formatted properly. | ✅ Pass |
| **TC-09** | **Search/View** | Attempt to view an account that does not exist | A/C No: 9999 | System displays error: "Account not found!" | ✅ Pass |
| **TC-10** | **Transaction History** | View Transaction History | A/C No: 1001 | Prints chronological logs of Account Creation, previously valid Deposits, and previously valid Withdrawals. | ✅ Pass |
| **TC-11** | **Main Menu Input** | Provide a non-numerical input to the menu | Choice: "A" | System catches `InputMismatchException` and prints: "Invalid Input! Please enter a numerical menu value." without crashing. | ✅ Pass |
| **TC-12** | **Main Menu Input** | Provide an out-of-bounds menu choice | Choice: 9 | System handles default switch case: "Invalid choice. Please select an option between 1 and 6." | ✅ Pass |

## Conclusion
All core functionalities, exception handling routines, and validation logic checkouts have been executed successfully. The system correctly identifies edge cases and proactively limits adverse operations without encountering fatal lifecycle crashes.
