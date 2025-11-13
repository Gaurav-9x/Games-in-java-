import java.util.Scanner;

public class quizGame {
    public static void main(String arr[]) {
        String question[] = { "1. What is the main function of a router ?",
                "2. Which part of the computer is considered the brain of computer ?",
                "3. What year was Facebook launched ?",
                "4. Who is know as the father of computer ?",
                "5. What was the first programming language ?" };

        String option[][] = {
                { "1. Storing files", "2. Encrypting data", "3. Directing Internet traffic", "4. Managing password" },
                { "1. CPU", "2. Hard Drive", "3. RAM", "4. GPU" },
                { "1. 2000", "2. 2004", "3. 2006", "4. 2008" },
                { "1. Stece jobs", "2. Bill Gates", "3. Alan turing", "4. Charles Babbage" },
                { "1. COBOL", "2. C", "3. Forton", "4. Assembly" } };

        int answers[] = { 3, 1, 2, 4, 3 };
        int score = 0;
        int guess;
        Scanner scanner = new Scanner(System.in);
        System.out.println("******************************");
        System.out.println("Welcome to the java Quiz game");
        System.out.println("******************************");
        for (int i = 0; i < question.length; i++) {
            System.out.println(question[i]);
            for (String options : option[i]) {
                System.out.println(options);
            }
            System.out.print("Ente your guess : ");
            guess = scanner.nextInt();

            if (guess == answers[i]) {
                System.out.println("***********");
                System.out.println("Correct");
                System.out.println("***********");
                score++;
            }
            else{
                System.out.println("***********");
                System.out.println(" Wrong! ");
                System.out.println("***********");
            }
        }
        System.out.println("Totoal score is : "+score+" out of "+question.length);
        scanner.close();

    }

}
