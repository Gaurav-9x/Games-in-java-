import java.util.Scanner;

public class cart {
    public static void main(String arr[]) {
        Scanner input = new Scanner(System.in);
        String item;
        double price;
        int quantity;
        char currency = '$';
        double total;
        System.out.print("What item whould you like to buy ? ");
        item = input.nextLine();
        System.out.print("What is the price for each ? ");
        price = input.nextDouble();
        System.out.print("How many whould you like ? ");
        quantity = input.nextInt();
        total = price * quantity;
        System.out.println("You have bought " + quantity + " " + item + "/s");
        System.out.println("Your total price is " + currency + total);
        input.close();
    }
}