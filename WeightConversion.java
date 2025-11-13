import java.util.Scanner;
public class WeightConversion {
    public static void main(String arr[]){
        Scanner scanner = new Scanner(System.in);
        double weight;
        double newWeight;
        int choice;
        System.out.println("Welcome to weight conversion program!!");
        System.out.println("1: convert 1 lbs to kg");
        System.out.println("2: convert 1 kg to lbs");

        System.out.print("Choice any option: ");
        choice = scanner.nextInt();

        if(choice  == 1){
            System.out.println("Enter the weight : ");
            weight = scanner.nextDouble();
            newWeight = weight * 0.453592;
            System.out.println("The new weight is : "+newWeight);

        }
        if(choice  == 2){
            System.out.println("Enter the weight : ");
            weight = scanner.nextDouble();
            newWeight = weight * 2.20462;
            System.out.println("The new weight is : "+newWeight);

        }
        else
        {
            System.out.println("Not a valid choise : ");
        }
        scanner.close();

    }
}
