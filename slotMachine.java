import java.util.Scanner;
import java.util.Random;

public class slotMachine {
    public static void main(String arr[]) {
        Scanner scanner = new Scanner(System.in);

        int balance = 100;
        int bet;
        int payout;
        String row[];
        String palyAgain;
        System.out.println("***************************");
        System.out.println("Welcome to java Slots");
        System.out.println("Symbols : & ^ $ # @");
        System.out.println("***************************");

        while (balance > 0) {
            System.out.println("User balance amount is $" + balance);
            System.out.print("Enter the bet amount : ");
            bet = scanner.nextInt();
            scanner.nextLine();
            if (bet > balance) {
                System.out.println("Insufficent funds : ");
                continue;
            } else if (bet <= 0) {
                System.out.println("Bet must be greater than 0 : ");
            } else {
                balance -= bet;
                System.out.println("&" + balance);
            }
            System.out.println("Spinning...");
            row = spinRow();
            printRow(row);
            payout = getPayout(row, bet);
            if (payout > 0) {
                System.out.println("You won $ " + payout);
                balance += payout;
            } else {
                System.out.println("Sorry you lost this round : ");
            }
            System.out.print("Enter Y/N for play again : ");
            palyAgain = scanner.nextLine().toUpperCase();
            if(!palyAgain.equals("Y")){
                break;
            }

        }
        System.out.println("Game over your final balance is $"+balance);
        scanner.close();
    }

    static String[] spinRow() {
        String symbols[] = { "&", "^", "$", "#", "@" };
        String row[] = new String[3];
        Random random = new Random();
        for (int i = 0; i < 3; i++) {
            row[i] = symbols[random.nextInt(symbols.length)];
        }
        return row;
    }

    static void printRow(String Row[]) {
        System.out.println("***************");
        System.out.println(" " + String.join(" | ", Row));
        System.out.println("***************");
    }

    static int getPayout(String row[], int bet) {
        if (row[0].equals(row[1]) && row[1].equals(row[2])) {
            return switch (row[0]) {
                case "&" -> bet * 3;
                case "^" -> bet * 4;
                case "$" -> bet * 5;
                case "#" -> bet * 10;
                case "@" -> bet * 20;
                default -> 0;
            };
        } else if (row[0].equals(row[1])) {
            return switch (row[0]) {
                case "&" -> bet * 2;
                case "^" -> bet * 3;
                case "$" -> bet * 4;
                case "#" -> bet * 5;
                case "@" -> bet * 10;
                default -> 0;
            };
        } else if (row[1].equals(row[2])) {
            return switch (row[1]) {
                case "&" -> bet * 2;
                case "^" -> bet * 3;
                case "$" -> bet * 4;
                case "#" -> bet * 5;
                case "@" -> bet * 10;
                default -> 0;
            };
        }
        return 0;
    }
}
