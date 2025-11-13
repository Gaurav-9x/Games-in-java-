import java.util.Scanner;

public class CompundInterest {
    public static void main(String arr[]) {
        Scanner scanner = new Scanner(System.in);
        double principle;
        double rate;
        int year;
        int timecompounded;
        double finalAmount;

        System.out.println("Enter the principle amount : ");
        principle = scanner.nextDouble();
        System.out.println("Enter the rate of intrest (in %) : ");
        rate = scanner.nextDouble();
        System.out.println("Enter the time compounded per year : ");
        timecompounded = scanner.nextInt();
        System.out.println("Enter the year : ");
        year = scanner.nextInt();

        finalAmount = principle * Math.pow(1 + (rate/100) / timecompounded, timecompounded * year);
        System.out.println("Total final amount have to pay : " + finalAmount);
        scanner.close();
    }
}
