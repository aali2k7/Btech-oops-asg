# Smart Banking System - Technical Report

## 1. Introduction
The Smart Banking System is a console-based Java application designed to simulate real-world banking operations. The core objective of this project is to implement fundamental Object-Oriented Programming (OOP) principles to build a robust, scalable, and secure application. This report outlines the system's class architecture, the OOP concepts incorporated, and the challenges faced during development along with their respective resolutions.

## 2. Class Design and UML Structure
The system is divided into four primary components: the abstract base class `BankAccount`, the specialized subclass `SavingsAccount`, the custom exception class `InsufficientBalanceException`, and the orchestrating `BankingSystem` class.

### UML Class Diagram
Below is a representational diagram of the system's structure using a standard UML-like flow:

```mermaid
classDiagram
    class BankAccount {
        <<abstract>>
        -static nextAccountNumber: int
        -accountNumber: int
        -accountHolderName: String
        -balance: double
        -accountType: String
        +BankAccount(accountHolderName: String, initialDeposit: double, accountType: String)
        +getAccountNumber(): int
        +getAccountHolderName(): String
        +setAccountHolderName(name: String): void
        +getBalance(): double
        +setBalance(balance: double): void
        +getAccountType(): String
        +deposit(amount: double): void
        +withdraw(amount: double)*: void
        +displayAccount(): void
    }

    class SavingsAccount {
        -static MIN_BALANCE: double = 500.0
        +SavingsAccount(accountHolderName: String, initialDeposit: double)
        +withdraw(amount: double): void
    }

    class InsufficientBalanceException {
        +InsufficientBalanceException(message: String)
    }

    class BankingSystem {
        -static accounts: ArrayList~BankAccount~
        -static scanner: Scanner
        +main(args: String[]): void
        -createAccount(): void
        -performDeposit(): void
        -performWithdraw(): void
        -viewAccount(): void
        -findAccount(): BankAccount
    }

    BankAccount <|-- SavingsAccount : Inheritance
    Exception <|-- InsufficientBalanceException : Inheritance
    BankingSystem --> BankAccount : Manages collection
    BankingSystem ..> InsufficientBalanceException : Handles exception
```

### Class Responsibilities
1. **BankAccount**: Acts as the blueprint for any account type. It handles all basic banking logic such as checking the balance, applying deposits, and auto-generating account numbers.
2. **SavingsAccount**: Extends the base account to specialize withdrawal rules by enforcing a minimum balance requirement natively.
3. **InsufficientBalanceException**: A standard customized `Exception` component meant to logically disconnect the failure reason from the main operational flow.
4. **BankingSystem**: Serving as the entry point (`main`), managing states using collections (`ArrayList`), and bridging user I/O with background object operations.

## 3. Object-Oriented Programming Concepts Implemented

The application rigorously adheres to the four pillars of OOPs:

### 3.1 Encapsulation
Encapsulation has been implemented by restricting direct access to object states. The `BankAccount` properties such as `balance`, `accountNumber`, and `accountHolderName` are strictly marked as `private`. They are securely manipulated or accessed only through authorized `public` getter and setter methods (e.g., `setBalance()`). This protects the integrity of the data and avoids unauthorized or accidental algorithmic modifications.

### 3.2 Abstraction
Abstraction hides the complex realities while exposing only the necessary details. The `BankAccount` class is declared as `abstract`, meaning it cannot be instantiated directly. Additionally, it defines an abstract method `withdraw(amount)`, forcing any subclass (like `SavingsAccount`) to implement its own specific withdrawal mechanism while allowing the user to simply invoke `.withdraw()` seamlessly without worrying about the underlying logic differences.

### 3.3 Inheritance
The `SavingsAccount` relies on the `BankAccount` class utilizing the `extends` keyword. This enables `SavingsAccount` to reuse all the parent class functionalities (like `deposit`, `displayAccount`) while modifying specific behaviors (the internal constraints of the `withdraw` method's limits). Similarly, `InsufficientBalanceException` extends from the core Java `Exception` class.

### 3.4 Polymorphism
Polymorphism allows objects to be treated as instances of their parent class rather than their actual class. Within this system:
* **Method Overriding**: The `withdraw()` method in `SavingsAccount` overrides the abstract version instantiated inside `BankAccount` to apply custom logic seamlessly.
* **Dynamic Binding**: In the `ArrayList<BankAccount>`, instances of `SavingsAccount` are stored broadly as `BankAccount` references. When the `withdraw` method is called on an account retrieved from the list, Java dynamically delegates the call to the correctly overridden `withdraw` logic defined in `SavingsAccount`. 

## 4. Challenges Faced & Resolutions

### Challenge 1: Managing States Across Multiple Instances
**Description**: Mapping and navigating multiple user accounts interactively over the application lifecycle without relying on an external persistent database structure. 
**Resolution**: We utilized Java's explicit Collections Framework, specifically the object list `ArrayList`. Keeping it heavily populated inside the static context of `BankingSystem` allowed unified state tracking inside the main program lifecycle, ensuring operations (like searching for accounts via `.findAccount()`) resolved easily without requiring complex memory management or crashes.

### Challenge 2: Handling Withdrawal Errors Smoothly Without System Exits
**Description**: Dealing with unauthorized string inputs, logic errors, or low balance amounts. Instead of silently failing or abruptly printing a fatal system stack trace when minimum balance criteria weren't met, a dynamic way of indicating transaction error was needed without exiting the while menu.
**Resolution**: Implemented robust Exception Handling. By designing a custom `InsufficientBalanceException` class and placing it inside an accurately scoped `try-catch` block surrounding `performWithdraw()`, we could safely intercept runtime deviations and elegantly reject the process without terminating the main operational menu loop.

### Challenge 3: Ensuring Uniqueness of Account Identifiers
**Description**: Generating unique account numbers for multiple accounts programmatically during a single continuous run, making sure there were zero risks of identifier overlapping or manual data replication.
**Resolution**: Implemented a `private static` variable named `nextAccountNumber` inside `BankAccount`. Because statically assigned variables fall into the overarching class context rather than a specialized object orientation context, when a new `BankAccount` instance is freshly constructed, the core constructor reliably grabs and increments the static variable counter synchronously (`this.accountNumber = ++nextAccountNumber`), preventing duplication risks efficiently.

## 5. Innovation / Additional Features
In addition to the core functional requirements, an automated **Transaction History System** has been deployed. The parent `BankAccount` now tracks deposits and withdrawals utilizing an internal `ArrayList<String> transactionHistory`, capturing the initial deposit and dynamically logging changes with string concatenation. The menu allows users to seamlessly retrieve their timeline of actions (`Option 5: View Transaction History`), elevating the core user experience and mirroring an enterprise solution feature. Furthermore, a robust `try-catch` mechanism inside the main menu loop natively handles `InputMismatchException` to prevent hard crashes when a user types characters instead of digits.

## 6. Conclusion
The console-driven Smart Banking System efficiently simulates a structurally sound standard core financial platform utilizing clear, modular patterns. Through the flawless integration of abstract class structuring, generic dynamic collections, polymorphism, and accurate exception interception, the project vividly covers and illustrates real-world enterprise practices and excellent object-oriented mastery in Java program design.
