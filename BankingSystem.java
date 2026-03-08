import java.util.ArrayList;
import java.util.Scanner;

// Custom Exception for handling low balance (Exception Handling)
class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

// Base abstract BankAccount class (Abstraction)
abstract class BankAccount {
    // Encapsulation - private variables and public getters
    private static int nextAccountNumber = 1000;
    private int accountNumber;
    private String accountHolderName;
    private double balance; // Fully encapsulated as private
    private String accountType;

    // Constructor to initialize object states
    public BankAccount(String accountHolderName, double initialDeposit, String accountType) {
        this.accountNumber = ++nextAccountNumber; // Auto-generated account number
        this.accountHolderName = accountHolderName;
        this.setBalance(initialDeposit);
        this.accountType = accountType;
    }

    // Getters and Setters for properties
    public int getAccountNumber() { return accountNumber; }
    public String getAccountHolderName() { return accountHolderName; }
    public void setAccountHolderName(String accountHolderName) { this.accountHolderName = accountHolderName; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
    public String getAccountType() { return accountType; }

    // Method to deposit money
    public void deposit(double amount) {
        if (amount > 0) {
            setBalance(getBalance() + amount);
            System.out.println("Deposited: $" + amount + " | New Balance: $" + getBalance());
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Abstract withdraw method to be defined by subclass
    public abstract void withdraw(double amount) throws InsufficientBalanceException;

    // Method to display user details
    public void displayAccount() {
        System.out.println("-------------------------------------------------");
        System.out.println("A/C No: " + getAccountNumber() + " | Name: " + getAccountHolderName() + 
                           " | Type: " + getAccountType() + " | Balance: $" + getBalance());
        System.out.println("-------------------------------------------------");
    }
}

// Derived class (Inheritance)
class SavingsAccount extends BankAccount {
    private static final double MIN_BALANCE = 500.0;

    public SavingsAccount(String accountHolderName, double initialDeposit) {
        // Calling parent constructor
        super(accountHolderName, initialDeposit, "Savings");
    }

    // Overriding withdraw method to include minimum balance rule
    @Override
    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
            return;
        }
        
        // Checking rule for insufficient balance
        if ((getBalance() - amount) < MIN_BALANCE) {
            throw new InsufficientBalanceException("Insufficient Balance! Minimum balance of $" + MIN_BALANCE + " must be maintained.");
        }
        
        setBalance(getBalance() - amount);
        System.out.println("Withdrew: $" + amount + " | New Balance: $" + getBalance());
    }
}

// Main class linking the menu-driven system
public class BankingSystem {
    
    // ArrayList to store multiple accounts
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
            System.out.println("4. View Account");
            System.out.println("5. Exit");
            System.out.print("Enter choice (1-5): ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Clear newline buffer

            switch (choice) {
                case 1: createAccount(); break;
                case 2: performDeposit(); break;
                case 3: performWithdraw(); break;
                case 4: viewAccount(); break;
                case 5:
                    System.out.println("Thank you for using Smart Banking System. Goodbye!");
                    scanner.close();
                    return; // Exit
                default:
                    System.out.println("Invalid choice. Please try again.");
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
            // Polymorphism: creating a Savings account stored as BankAccount representation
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
                // Handling the potential exception thrown by the withdraw method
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

    // Common utility method to find accounts by auto-generated account numbers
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
