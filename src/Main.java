import java.util.Scanner;

/**
 * Main - Entry point for the ATM Simulator application.
 *
 * Creates a UserAccount with an initial balance, then launches
 * an ATMachine session where the user can interact through a
 * console-based menu until they choose to exit.
 *
 * @author  Zohaib Hassan
 * @version 1.0
 */
public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // ── Welcome Banner ──
        System.out.println("═══════════════════════════════════════");
        System.out.println("       Welcome to JavaATM Simulator    ");
        System.out.println("═══════════════════════════════════════");
        System.out.println("  Developed by: Zohaib Hassan");
        System.out.println("  Account loaded with PKR 5,000 balance");
        System.out.println("═══════════════════════════════════════");

        // Create user account with an initial balance of PKR 5000
        UserAccount myAccount = new UserAccount(5000.00);

        // Link the account to the ATM machine
        ATMachine atm = new ATMachine(myAccount);

        // ── Run ATM loop until user chooses Exit ──
        while (true) {
            // Show the ATM menu options
            atm.showMenu();

            // Read user's menu choice
            System.out.print("\n  Enter your choice (1-4): ");
            int userChoice = scanner.nextInt();

            // Process the selected option
            atm.handleMenuOption(userChoice);
        }
    }
}
