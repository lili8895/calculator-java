import java.util.Scanner;

public class Main {
    // Array to store results of all operations
    private static final double[] results = new double[100];
    private static int resultsCount = 0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Calculator ===");

        while (true) {
            System.out.print("Enter operation (+, -, *, /): ");
            String operation = scanner.next();

            System.out.print("Enter first number: ");
            double a = readDouble(scanner);

            System.out.print("Enter second number: ");
            double b = readDouble(scanner);

            double result;

            // If both numbers are integers and it's not division — call int overload
            if (a == (int) a && b == (int) b && !operation.equals("/")) {
                int intA = (int) a;
                int intB = (int) b;
                result = calculate(intA, intB, operation);
            } else {
                result = calculate(a, b, operation);
            }

            System.out.println("Result: " + result);

            // Save result to array
            if (resultsCount < results.length) {
                results[resultsCount++] = result;
            }

            // Recursive factorial
            System.out.print("Do you want to calculate factorial? (1 - yes, 0 - no): ");
            int answer = scanner.nextInt();
            if (answer == 1) {
                System.out.print("Enter integer for factorial: ");
                int n = scanner.nextInt();
                if (n < 0) {
                    System.out.println("Factorial of negative number is undefined.");
                } else {
                    System.out.println("Factorial " + n + " = " + factorial(n));
                }
            }

            System.out.print("Do another operation? (1 - yes, 0 - no): ");
            int cont = scanner.nextInt();
            if (cont == 0) {
                break;
            }
        }

        System.out.print("Saved results in array: ");
        for (int i = 0; i < resultsCount; i++) {
            System.out.print(results[i] + " ");
        }
        System.out.println();

        scanner.close();
    }

    // Reads double, accepts both dot and comma
    private static double readDouble(Scanner scanner) {
        String s = scanner.next().replace(',', '.');
        return Double.parseDouble(s);
    }

    // === Overloaded calculator methods (int and double) ===

    static int calculate(int a, int b, String op) {
        switch (op) {
            case "+": return add(a, b);
            case "-": return subtract(a, b);
            case "*": return multiply(a, b);
            case "/": return divide(a, b);
            default: throw new IllegalArgumentException("Unknown operation: " + op);
        }
    }

    static double calculate(double a, double b, String op) {
        switch (op) {
            case "+": return add(a, b);
            case "-": return subtract(a, b);
            case "*": return multiply(a, b);
            case "/": return divide(a, b);
            default: throw new IllegalArgumentException("Unknown operation: " + op);
        }
    }

    static int add(int a, int b) { return a + b; }
    static double add(double a, double b) { return a + b; }

    static int subtract(int a, int b) { return a - b; }
    static double subtract(double a, double b) { return a - b; }

    static int multiply(int a, int b) { return a * b; }
    static double multiply(double a, double b) { return a * b; }

    static int divide(int a, int b) {
        if (b == 0) throw new ArithmeticException("Division by zero!");
        return a / b;
    }

    static double divide(double a, double b) {
        if (b == 0) throw new ArithmeticException("Division by zero!");
        return a / b;
    }

    // === Recursive factorial ===
    static long factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }
}