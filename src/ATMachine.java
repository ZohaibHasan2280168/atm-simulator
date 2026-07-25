import java.util.Scanner;

/**
 * ATMachine - Simulates an ATM interface connected to a user's bank account.
 *
 * Provides a console-based menu allowing users to:
 *   - Withdraw money
 *   - Deposit money
 *   - Check account balance
 *   - Exit the session
 *
 * Uses enhanced switch expression (Java 14+) for clean option handling.
 *
 * @author  Zohaib Hassan
 * @version 1.0
 */
public class ATMachine {

    // The bank account linked to this ATM session
    private final UserAccount linkedAccount;

    // Scanner for reading user input from console
    private final Scanner inputReader = new Scanner(System.in);

    /**
     * Constructs an ATMachine linked to a specific UserAccount.
     *
     * @param linkedAccount The user's bank account to perform operations on
     */
    public ATMachine(UserAccount linkedAccount) {
        this.linkedAccount = linkedAccount;
    }

    /**
     * Displays the main ATM menu options to the console.
     */
    public void showMenu() {
        System.out.println("\n╔══════════════════════════════╗");
        System.out.println("║         ATM MAIN MENU        ║");
        System.out.println("╠══════════════════════════════╣");
        System.out.println("║  1. Withdraw Cash            ║");
        System.out.println("║  2. Deposit Cash             ║");
        System.out.println("║  3. Check Balance            ║");
        System.out.println("║  4. Exit                     ║");
        System.out.println("╚══════════════════════════════╝");
    }

    /**
     * Processes the user's selected menu option using enhanced switch expression.
     *
     * @param selectedOption The integer option chosen by the user (1-4)
     */
    public void handleMenuOption(int selectedOption) {
        // Enhanced switch expression — cleaner than traditional switch-case
        switch (selectedOption) {
            case 1 -> processWithdrawal();
            case 2 -> processDeposit();
            case 3 -> showBalance();
            case 4 -> {
                System.out.println("\n✓  Session ended. Thank you for using JavaATM. Goodbye!");
                System.exit(0);
            }
            default -> System.out.println("⚠  Invalid option selected. Please choose between 1-4.");
        }
    }

    /**
     * Handles the withdrawal flow.
     * Reads amount from user and delegates to UserAccount.withdraw().
     */
    private void processWithdrawal() {
        System.out.print("\n  Enter withdrawal amount (PKR): ");
        double requestedAmount = inputReader.nextDouble();

        // Basic validation before passing to account
        if (requestedAmount > 0) {
            linkedAccount.withdraw(requestedAmount);
        } else {
            System.out.println("⚠  Amount must be a positive number.");
        }
    }

    /**
     * Handles the deposit flow.
     * Reads amount from user and delegates to UserAccount.deposit().
     */
    private void processDeposit() {
        System.out.print("\n  Enter deposit amount (PKR): ");
        double depositedAmount = inputReader.nextDouble();

        // Reject zero or negative deposits
        if (depositedAmount > 0) {
            linkedAccount.deposit(depositedAmount);
        } else {
            System.out.println("⚠  Deposit amount must be greater than zero.");
        }
    }

    /**
     * Displays the current account balance to the user.
     */
    private void showBalance() {
        System.out.printf("%n  ► Current Balance: PKR %.2f%n", linkedAccount.getBalance());
    }
}
