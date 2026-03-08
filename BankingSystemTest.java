/**
 * Automated Test Class for the Smart Banking System.
 * This class isolates and tests the core domain logic natively without requiring the Scanner menu.
 * To run:
 * 1. javac BankingSystemTest.java
 * 2. java BankingSystemTest
 */
public class BankingSystemTest {

    public static void main(String[] args) {
        System.out.println("Starting Automated Tests for Smart Banking System...\n");
        int passed = 0;
        int failed = 0;

        // --- TEST 1: Account Creation ---
        System.out.println("TEST 1: Account Creation");
        BankAccount acc1 = new SavingsAccount("Alice Student", 1000.0);
        if (acc1.getAccountNumber() > 1000 && acc1.getBalance() == 1000.0) {
            System.out.println("[PASS] Account created with correct initial parameters.");
            passed++;
        } else {
            System.out.println("[FAIL] Account creation logic failed.");
            failed++;
        }

        // --- TEST 2: Valid Deposit ---
        System.out.println("\nTEST 2: Valid Deposit ($500)");
        acc1.deposit(500.0);
        if (acc1.getBalance() == 1500.0) {
            System.out.println("[PASS] Deposit logic updated balance correctly.");
            passed++;
        } else {
            System.out.println("[FAIL] Deposit logic failed.");
            failed++;
        }

        // --- TEST 3: Invalid Negative Deposit ---
        System.out.println("\nTEST 3: Invalid Negative Deposit (-$100)");
        acc1.deposit(-100.0);
        if (acc1.getBalance() == 1500.0) {
            System.out.println("[PASS] Negative deposit successfully rejected.");
            passed++;
        } else {
            System.out.println("[FAIL] Negative deposit incorrectly altered balance.");
            failed++;
        }

        // --- TEST 4: Valid Withdrawal ---
        System.out.println("\nTEST 4: Valid Withdrawal ($200)");
        try {
            acc1.withdraw(200.0);
            if (acc1.getBalance() == 1300.0) {
                System.out.println("[PASS] Valid withdrawal processed successfully.");
                passed++;
            } else {
                System.out.println("[FAIL] Balance incorrect after withdrawal.");
                failed++;
            }
        } catch (InsufficientBalanceException e) {
            System.out.println("[FAIL] Unexpected InsufficientBalanceException thrown.");
            failed++;
        }

        // --- TEST 5: Invalid Withdrawal (Breaking the MIN_BALANCE rule of $500) ---
        System.out.println("\nTEST 5: Invalid Withdrawal (Triggering custom InsufficientBalanceException)");
        try {
            // Balance is 1300. Withdrawing 1000 leaves 300 (Below 500 minimum limit)
            acc1.withdraw(1000.0);
            System.out.println("[FAIL] Withdrawal proceeded despite breaking MIN_BALANCE rules.");
            failed++;
        } catch (InsufficientBalanceException e) {
            System.out.println("[PASS] Custom exception correctly intercepted the invalid withdrawal.");
            System.out.println("       Exception Message: " + e.getMessage());
            passed++;
        }

        // --- TEST RESULTS ---
        System.out.println("\n=================================");
        System.out.println("Test Execution Summary:");
        System.out.println("Total Tests: " + (passed + failed));
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        System.out.println("=================================");
    }
}
