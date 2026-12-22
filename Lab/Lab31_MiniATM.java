import java.util.Scanner;

/**
 * A mini ATM application with PIN login, deposit and withdrawal.
 *
 * @author ChhinhLong ChheangLy
 * @version 1.0
 */
public class Lab31_MiniATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int CORRECT_PIN = 1234;
        final int MAX_ATTEMPTS = 3;

        double balance = 500.00;
        boolean isAuthenticated = false;

        for (int attempt = 1; attempt <= MAX_ATTEMPTS; attempt++) {
            System.out.print("Enter PIN: ");
            int pin = sc.nextInt();

            if (pin == CORRECT_PIN) {
                isAuthenticated = true;
                System.out.println("Login successful!");
                break;
            }

            int remainingAttempts = MAX_ATTEMPTS - attempt;
            if (remainingAttempts > 0) {
                System.out.println("Incorrect PIN! Attempts left: " + remainingAttempts);
            } else {
                System.out.println("Card Locked!");
            }
        }

        if (isAuthenticated) {
            int choice;

            do {
                System.out.println("\n=== MINI ATM ===");
                System.out.println("1. Check Balance");
                System.out.println("2. Deposit");
                System.out.println("3. Withdraw");
                System.out.println("0. Exit");
                System.out.print("Select option: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        System.out.printf("Current balance: $%.2f%n", balance);
                        break;
                    case 2:
                        System.out.print("Enter deposit amount: ");
                        double deposit = sc.nextDouble();

                        while (deposit <= 0) {
                            System.out.print("Invalid! Enter amount greater than 0: ");
                            deposit = sc.nextDouble();
                        }

                        balance += deposit;
                        System.out.printf("Deposit successful. Balance: $%.2f%n", balance);
                        break;
                    case 3:
                        System.out.print("Enter withdrawal amount: ");
                        double withdrawal = sc.nextDouble();

                        while (withdrawal <= 0) {
                            System.out.print("Invalid! Enter amount greater than 0: ");
                            withdrawal = sc.nextDouble();
                        }

                        if (withdrawal > balance) {
                            System.out.printf("Insufficient Balance! Available: $%.2f%n", balance);
                        } else {
                            balance -= withdrawal;
                            System.out.printf("Please take your cash. Balance: $%.2f%n", balance);
                        }
                        break;
                    case 0:
                        System.out.println("Thank you for using the Mini ATM!");
                        break;
                    default:
                        System.out.println("Invalid option! Please select 0-3.");
                }
            } while (choice != 0);
        }

        sc.close();
    }
}
