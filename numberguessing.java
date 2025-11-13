import java.util.Scanner;
import java.util.Random;
public class numberguessing{
    public static void main(String arr[]){
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int guess,attemted = 0,randomnumber;
        randomnumber = random.nextInt(0,10);

        System.out.println("Number Guessing Game");
        System.out.println("Guess a number between 1 to 9");
        do{
            System.out.print("Enter a guess : ");
            guess = scanner.nextInt();
            attemted++;
        }while(guess != randomnumber);
        System.out.println("You have won : ");
        System.out.println("how many attemeted to taken for guessing the number : "+attemted);
        scanner.close();
    }
}