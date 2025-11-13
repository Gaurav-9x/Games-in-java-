import java.util.Scanner;

public class calculater {
    public static void main(String arr[]) {
        double num1, num2;
        char operator;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the first number : ");
        num1 = scanner.nextDouble();
        System.out.print("Enter the operator for operation (+,-,*,/,%) : ");
        operator = scanner.next().charAt(0);
        System.out.print("Enter the second number : ");
        num2 = scanner.nextDouble();
        double result;

        switch (operator) {
            case '+':
                result = num1 + num2;
                System.out.print("Total is = "+result);
                break;
            case '-':
                result = num1 - num2;
                System.out.print("Total is = "+result);
                break;
            case '*':
                result = num1 * num2;
                System.out.print("Total is = "+result);
                break;
            case '/':
                result = num1 / num2;
                System.out.print("Total is = "+result);
                break;
            case '%':
                result = num1 % num2;
                System.out.print("Total is = "+result);
                break;
            default:
                System.out.print("Not a operator.");
                break;
        }
        scanner.close();
    }
}
