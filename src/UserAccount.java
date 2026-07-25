/**
 * UserAccount - Represents a bank account with basic transaction capabilities.
 *
 * Stores the account holder's balance and provides methods to:
 *   - Deposit funds
 *   - Withdraw funds (with balance validation)
 *   - Retrieve current balance
 *
 * This class is used by ATMachine to perform account operations.
 *
 * @author  Zohaib Hassan
 * @version 1.0
 */
public class UserAccount {

    // Current account balance — starts at 0 if not initialized
    private double accountBalance;

    /**
     * Creates a new UserAccount with the specified opening balance.
     *
     * @param openingBalance The initial balance to set for the account
     */
    public UserAccount(double openingBalance) {
        // Ensure opening balance is not negative
        if (openingBalance < 0) {
            System.out.println("⚠  Opening balance cannot be negative. Setting to 0.");
            this.accountBalance = 0;
        } else {
            this.accountBalance = openingBalance;
        }
    }

    /**
     * Returns the current account balance.
     *
     * @return Current balance as a double
     */
    public double getBalance() {
        return accountBalance;
    }

    /**
     * Deposits the specified amount into the account.
     * Updates balance and prints a confirmation message.
     *
     * @param amount Amount to deposit (must be positive)
     */
    public void deposit(double amount) {
        // Add the deposit amount to current balance
        accountBalance += amount;
        System.out.printf("%n  ✓  Deposit of PKR %.2f successful!%n", amount);
        System.out.printf("  ►  New Balance: PKR %.2f%n", accountBalance);
    }

    /**
     * Withdraws the specified amount from the account if funds are sufficient.
     * Prints a success message on success, or an error if balance is too low.
     *
     * @param amount Amount to withdraw (must not exceed current balance)
     */
    public void withdraw(double amount) {
        // Check if the account has enough funds for withdrawal
        if (amount <= accountBalance) {
            accountBalance -= amount;
            System.out.printf("%n  ✓  Withdrawn PKR %.2f successfully.%n", amount);
            System.out.printf("  ►  Remaining Balance: PKR %.2f%n", accountBalance);
        } else {
            // Inform user of insufficient funds
            System.out.printf("%n  ✗  Withdrawal failed. Insufficient funds.%n");
            System.out.printf("  ►  Available Balance: PKR %.2f%n", accountBalance);
        }
    }
}
