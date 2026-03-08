import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Custom Exception for handling low balance scenarios.
 * This demonstrates the Exception Handling OOP concept.
 */
class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

/**
 * Base abstract BankAccount class.
 * Demonstrates Abstraction and Encapsulation.
 */
abstract class BankAccount {
    // Encapsulated private fields
    private static int nextAccountNumber = 1000;
    private int accountNumber;
    private String accountHolderName;
    private double balance;
    private String accountType;
    
    // Innovation: Transaction History tracking
    protected ArrayList<String> transactionHistory;

    /**
     * Constructor to initialize object states
     */
    public BankAccount(String accountHolderName, double initialDeposit, String accountType) {
        this.accountNumber = ++nextAccountNumber; // Auto-generated account number
        this.accountHolderName = accountHolderName;
        this.setBalance(initialDeposit);
        this.accountType = accountType;
        this.transactionHistory = new ArrayList<>();
        this.transactionHistory.add("Account opened with Initial Deposit: $" + initialDeposit);
    }

    // Getters and Setters ensuring strict Encapsulation
    public int getAccountNumber() { return accountNumber; }
    public String getAccountHolderName() { return accountHolderName; }
    public void setAccountHolderName(String accountHolderName) { this.accountHolderName = accountHolderName; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
    public String getAccountType() { return accountType; }

    /**
     * Method to deposit money into the account
     * @param amount The amount to deposit
     */
    public void deposit(double amount) {
        if (amount > 0) {
            setBalance(getBalance() + amount);
            String transactionRecord = "Deposited: $" + amount + " | New Balance: $" + getBalance();
            transactionHistory.add(transactionRecord);
            System.out.println(transactionRecord);
        } else {
            System.out.println("Invalid deposit amount. Must be greater than zero.");
        }
    }

    /**
     * Abstract withdraw method to be defined by subclass.
     * Demonstrates Abstraction and Polymorphism.
     */
    public abstract void withdraw(double amount) throws InsufficientBalanceException;

    /**
     * Method to display general user details
     */
    public void displayAccount() {
        System.out.println("-------------------------------------------------");
        System.out.println("A/C No: " + getAccountNumber() + " | Name: " + getAccountHolderName() + 
                           " | Type: " + getAccountType() + " | Balance: $" + getBalance());
        System.out.println("-------------------------------------------------");
    }

    /**
     * Innovation Feature: Method to display the transaction history
     */
    public void displayTransactionHistory() {
        System.out.println("--- Transaction History for A/C No: " + getAccountNumber() + " ---");
        for (String record : transactionHistory) {
            System.out.println("- " + record);
        }
        System.out.println("-------------------------------------------------");
    }
}

/**
 * Derived class for Savings Account.
 * Demonstrates Inheritance and Polymorphism (Method Overriding).
 */
class SavingsAccount extends BankAccount {
    private static final double MIN_BALANCE = 500.0;

    public SavingsAccount(String accountHolderName, double initialDeposit) {
        // Calling parent constructor using super() keyword
        super(accountHolderName, initialDeposit, "Savings");
    }

    /**
     * Overriding withdraw method to enforce minimum balance rule.
     */
    @Override
    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount. Must be greater than zero.");
            return;
        }
        
        // Checking business rule for insufficient balance natively
        if ((getBalance() - amount) < MIN_BALANCE) {
            throw new InsufficientBalanceException("Insufficient Balance! Minimum balance of $" + MIN_BALANCE + " must be maintained.");
        }
        
        setBalance(getBalance() - amount);
        String transactionRecord = "Withdrew: $" + amount + " | New Balance: $" + getBalance();
        transactionHistory.add(transactionRecord);
        System.out.println(transactionRecord);
    }
}

/**
 * Main class orchestrating the menu-driven banking system.
 */
public class BankingSystem {
    
    // Collection to store multiple accounts
    private static ArrayList<BankAccount> accounts = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=====================================");
        System.out.println("   Welcome to Smart Banking System   ");
        System.out.println("=====================================");

        while (true) {
            System.out.println("\nOptions:");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. View Account Details");
            System.out.println("5. View Transaction History (New Feature)");
            System.out.println("6. Exit");
            System.out.print("Enter choice (1-6): ");

            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // Clear newline buffer

                switch (choice) {
                    case 1: createAccount(); break;
                    case 2: performDeposit(); break;
                    case 3: performWithdraw(); break;
                    case 4: viewAccount(); break;
                    case 5: viewTransactionHistory(); break;
                    case 6:
                        System.out.println("Thank you for using Smart Banking System. Goodbye!");
                        scanner.close();
                        return; // Exit application
                    default:
                        System.out.println("Invalid choice. Please select an option between 1 and 6.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid Input! Please enter a numerical menu value.");
                scanner.nextLine(); // Clear bad input buffer
            }
        }
    }

    private static void createAccount() {
        System.out.print("Enter Account Holder Name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter Initial Deposit (Min $500 to open): $");
        double initialDeposit = scanner.nextDouble();

        if (initialDeposit < 500) {
            System.out.println("Failed! A minimum of $500 is required to open a Savings Account.");
        } else {
            // Polymorphism: Assigning a SavingsAccount object to a BankAccount reference
            BankAccount newAcc = new SavingsAccount(name, initialDeposit);
            accounts.add(newAcc);
            System.out.println("Account Created Successfully! Your A/C number is: " + newAcc.getAccountNumber());
        }
    }

    private static void performDeposit() {
        BankAccount acc = findAccount();
        if (acc != null) {
            System.out.print("Enter deposit amount: $");
            double amount = scanner.nextDouble();
            acc.deposit(amount);
        }
    }

    private static void performWithdraw() {
        BankAccount acc = findAccount();
        if (acc != null) {
            System.out.print("Enter withdrawal amount: $");
            double amount = scanner.nextDouble();
            try {
                // Potential exception thrown by withdraw is caught below
                acc.withdraw(amount);
            } catch (InsufficientBalanceException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static void viewAccount() {
        BankAccount acc = findAccount();
        if (acc != null) {
            acc.displayAccount();
        }
    }

    private static void viewTransactionHistory() {
        BankAccount acc = findAccount();
        if (acc != null) {
            acc.displayTransactionHistory();
        }
    }

    /**
     * Common utility method to search for an account using its ID.
     * @return BankAccount if found, else null.
     */
    private static BankAccount findAccount() {
        System.out.print("Enter Account Number: ");
        int accNum = scanner.nextInt();
        
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber() == accNum) {
                return acc;
            }
        }
        
        System.out.println("Account not found!");
        return null;
    }
}
