import java.util.Scanner;

public class bankingProgram {
    static double balance = 0.0; // Global variable to store account balance

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        double amount;

        while (running) {
            System.out.println("\n***************");
            System.out.println("1. Show Balance.");
            System.out.println("2. Deposit.");
            System.out.println("3. Withdraw.");
            System.out.println("4. Exit.");
            System.out.println("***************");
            System.out.print("Enter a number between 1 to 4: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    showBalance();
                    break;
                case 2:
                    System.out.print("Enter the amount to deposit: $");
                    amount = scanner.nextDouble();
                    deposit(amount);
                    break;
                case 3:
                    System.out.print("Enter the amount to withdraw: $");
                    amount = scanner.nextDouble();
                    withdraw(amount);
                    break;
                case 4:
                    running = false;
                    System.out.println("Exiting the banking system. Have a great day!");
                    break;
                default:
                    System.out.println("Invalid input! Please enter a number between 1 and 4.");
                    break;
            }
        }
        scanner.close();
    }

    static void showBalance() {
        System.out.println("Total balance in your bank: $" + balance);
    }

    static void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("$" + amount + " has been deposited.");
        } else {
            System.out.println("Deposit amount must be greater than zero!");
        }
    }

    static void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("$" + amount + " has been withdrawn.");
        } else if (amount > balance) {
            System.out.println("Error: Insufficient funds!");
        } else {
            System.out.println("Withdrawal amount must be greater than zero!");
        }
    }
}
