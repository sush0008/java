import java.util.ArrayList;
import java.util.Scanner;

public class ATM {
    // Account details
    private static int balance = 10000;    // initial balance
    private static int pin = 1234;         // default PIN
    private static ArrayList<String> history = new ArrayList<>(); // transaction history

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== Welcome to ATM Simulator =====");

        // Step 1: Authenticate PIN
        System.out.print("Enter your PIN: ");
        int enteredPin = sc.nextInt();

        if (enteredPin == pin) {
            int choice;
            do {
                // Step 2: ATM Menu
                System.out.println("\n----- ATM Menu -----");
                System.out.println("1. Check Balance");
                System.out.println("2. Deposit");
                System.out.println("3. Withdraw");
                System.out.println("4. View Transaction History");
                System.out.println("5. Change PIN");
                System.out.println("6. Exit");
                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        // check balance
                        System.out.println("Your Balance: ₹" + balance);
                        history.add("Checked Balance: ₹" + balance);
                        break;

                    case 2:
                        // deposit
                        System.out.print("Enter amount to deposit: ₹");
                        int depositAmount = sc.nextInt();
                        if (depositAmount > 0) {
                            balance += depositAmount;
                            System.out.println("₹" + depositAmount + " deposited successfully.");
                            history.add("Deposited: ₹" + depositAmount);
                        } else {
                            System.out.println("Invalid deposit amount!");
                        }
                        break;

                    case 3:
                        // withdraw
                        System.out.print("Enter amount to withdraw: ₹");
                        int withdrawAmount = sc.nextInt();
                        if (withdrawAmount > 0 && withdrawAmount <= balance) {
                            balance -= withdrawAmount;
                            System.out.println("₹" + withdrawAmount + " withdrawn successfully.");
                            history.add("Withdrew: ₹" + withdrawAmount);
                        } else {
                            System.out.println("Insufficient balance or invalid amount!");
                        }
                        break;

                    case 4:
                        // transaction history
                        System.out.println("\n--- Transaction History ---");
                        if (history.isEmpty()) {
                            System.out.println("No transactions yet.");
                        } else {
                            for (String record : history) {
                                System.out.println(record);
                            }
                        }
                        break;

                    case 5:
                        // change PIN
                        System.out.print("Enter your current PIN: ");
                        int currentPin = sc.nextInt();
                        if (currentPin == pin) {
                            System.out.print("Enter new PIN: ");
                            int newPin = sc.nextInt();
                            pin = newPin;
                            System.out.println("PIN changed successfully!");
                            history.add("PIN Changed");
                        } else {
                            System.out.println("Incorrect current PIN!");
                        }
                        break;

                    case 6:
                        // exit
                        System.out.println("Thank you for using the ATM. Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } while (choice != 6);

        } else {
            System.out.println("❌ Incorrect PIN. Access Denied!");
        }

        sc.close();
    }
}
