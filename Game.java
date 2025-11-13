import java.util.Scanner;
public class Game{
    public static void main(String arr[]){

        //Mad Libs game
        Scanner input = new Scanner(System.in);
        String adjective1;
        String noun1;
        String adjective2;
        String verb1;
        String adjective3;
        System.out.println("Enter an adjective (description): ");
        adjective1 = input.nextLine();
        System.out.println("Enter a noun (animal or person): ");
        noun1 = input.nextLine();
        System.out.println("Enter an adjective (description): ");
        adjective2 = input.nextLine();
        System.out.println("Enter the verb end with -ing (action): ");
        verb1 = input.nextLine();
        System.out.println("Enter the adjective (desription): ");
        adjective3 = input.nextLine();

        adjective3 = input.nextLine();
        System.out.println("Today I want to a "+adjective1+" zoo.");
        System.out.println("In an exhibit, I saw a "+noun1+".");
        System.out.println(noun1+" was " + adjective2 + " and "+verb1+" !");
        System.out.println("I was "+adjective3+"!");
        input.close();
    }
} 