import java.util.Scanner;
import java.util.Random;

public class RockPaperScissor {
    public static void main(String arr[]) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        String choice[] = { "rock", "paper", "scissor" };
        String playerChoice;
        String ComputerChoice;
        String playAgain = "Yes";
        do{
            System.out.print("Enter your Move (rock,paper,scissor) : ");
            playerChoice = scanner.nextLine().toLowerCase();
            if (!playerChoice.equals("rock") && !playerChoice.equals("paper") && !playerChoice.equals("scissor")) {
                System.out.println("Invalid Input");
            }
            ComputerChoice = choice[random.nextInt(0, 3)];
            System.out.println("Computer Choise : " + ComputerChoice);
            if (playerChoice.equals(ComputerChoice)) {
                System.out.println("Match is tie!!");
            } else if (playerChoice.equals("rock") && ComputerChoice.equals("scissor")
                    || playerChoice.equals("scissor") && ComputerChoice.equals("paper")
                    || playerChoice.equals("paper") && ComputerChoice.equals("rock")) {
                System.out.println("You Won!!");
            } else {
                System.out.println("You loss!!");
            }
            System.out.print("(yes/no) for playagain : ");
            playAgain = scanner.nextLine().toLowerCase();

        }while(playAgain.equals("yes"));

        scanner.close();
    }
}