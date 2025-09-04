import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== Calculator Menu =====");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Square");
            System.out.println("6. Cube");
            System.out.println("7. Factorial");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: 
                    System.out.print("Enter first number: ");
                    double a1 = sc.nextDouble();
                    System.out.print("Enter second number: ");
                    double b1 = sc.nextDouble();
                    System.out.println("Result: " + (a1 + b1));
                    break;

                case 2:
                    System.out.print("Enter first number: ");
                    double a2 = sc.nextDouble();
                    System.out.print("Enter second number: ");
                    double b2 = sc.nextDouble();
                    System.out.println("Result: " + (a2 - b2));
                    break;

                case 3:
                    System.out.print("Enter first number: ");
                    double a3 = sc.nextDouble();
                    System.out.print("Enter second number: ");
                    double b3 = sc.nextDouble();
                    System.out.println("Result: " + (a3 * b3));
                    break;

                case 4:
                    System.out.print("Enter numerator: ");
                    double num = sc.nextDouble();
                    System.out.print("Enter denominator: ");
                    double den = sc.nextDouble();
                    if (den != 0) {
                        System.out.println("Result: " + (num / den));
                    } else {
                        System.out.println("Error: Division by zero not allowed.");
                    }
                    break;

                case 5: 
                    System.out.print("Enter a number: ");
                    double sq = sc.nextDouble();
                    System.out.println("Square: " + (sq * sq));
                    break;

                case 6: 
                    System.out.print("Enter a number: ");
                    double cube = sc.nextDouble();
                    System.out.println("Cube: " + (cube * cube * cube));
                    break;

                case 7:
                    System.out.print("Enter a number: ");
                    int n = sc.nextInt();
                    long fact = 1;
                    for (int i = 1; i <= n; i++) {
                        fact *= i;
                    }
                    System.out.println("Factorial: " + fact);
                    break;

                case 0:
                    System.out.println("Exiting... Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 0);

        sc.close();
    }
}
