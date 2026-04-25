import java.util.Scanner;
public class EnhancedCalsi {
    static double add(double a, double b) {
        return a + b;
    }

    static double subtract(double a, double b) {
        return a - b;
    }

    static double multiply(double a, double b) {
        return a * b;
    }

    static double divide(double a, double b) {
        if (b == 0) {
            System.out.println("Error: Cannot divide by zero!");
            return 0;
        }
        return a / b;
    }
    static double squareRoot(double a) {
        return Math.sqrt(a);
    }

    static double power(double a, double b) {
        return Math.pow(a, b);
    }
    static double celsiusToFahrenheit(double c) {
        return (c * 9 / 5) + 32;
    }

    static double fahrenheitToCelsius(double f) {
        return (f - 32) * 5 / 9;
    }
    static double inrToUsd(double inr) {
        double rate = 0.012; // Example rate
        return inr * rate;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== Enhanced Calculator =====");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Square Root");
            System.out.println("6. Power");
            System.out.println("7. Celsius to Fahrenheit");
            System.out.println("8. Fahrenheit to Celsius");
            System.out.println("9. INR to USD");
            System.out.println("10. Exit");

            System.out.print("Choose an option: ");
            choice = sc.nextInt();

            double a, b;

            switch (choice) {

                case 1:
                    System.out.print("Enter two numbers: ");
                    a = sc.nextDouble();
                    b = sc.nextDouble();
                    System.out.println("Result: " + add(a, b));
                    break;

                case 2:
                    System.out.print("Enter two numbers: ");
                    a = sc.nextDouble();
                    b = sc.nextDouble();
                    System.out.println("Result: " + subtract(a, b));
                    break;

                case 3:
                    System.out.print("Enter two numbers: ");
                    a = sc.nextDouble();
                    b = sc.nextDouble();
                    System.out.println("Result: " + multiply(a, b));
                    break;

                case 4:
                    System.out.print("Enter two numbers: ");
                    a = sc.nextDouble();
                    b = sc.nextDouble();
                    System.out.println("Result: " + divide(a, b));
                    break;

                case 5:
                    System.out.print("Enter a number: ");
                    a = sc.nextDouble();
                    System.out.println("Square Root: " + squareRoot(a));
                    break;

                case 6:
                    System.out.print("Enter base and exponent: ");
                    a = sc.nextDouble();
                    b = sc.nextDouble();
                    System.out.println("Result: " + power(a, b));
                    break;

                case 7:
                    System.out.print("Enter Celsius: ");
                    a = sc.nextDouble();
                    System.out.println("Fahrenheit: " + celsiusToFahrenheit(a));
                    break;

                case 8:
                    System.out.print("Enter Fahrenheit: ");
                    a = sc.nextDouble();
                    System.out.println("Celsius: " + fahrenheitToCelsius(a));
                    break;

                case 9:
                    System.out.print("Enter INR: ");
                    a = sc.nextDouble();
                    System.out.println("USD: " + inrToUsd(a));
                    break;

                case 10:
                    System.out.println("Exiting Calculator...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 10);

        sc.close();
    }
}