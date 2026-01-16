import java.util.Scanner;

public class CalculatorApp {

    // Static variable (shared across all objects)
    static String appName = "Interactive Java Calculator";

    // Instance variable (belongs to object)
    int calculationCount = 0;

    public static void main(String[] args) {

        // Local variables (exist only inside this method)

        // Primitive data types
        byte smallNumber = 10;        // 1 byte – saves memory
        short shortNumber = 1000;     // 2 bytes
        int intNumber = 100000;       // 4 bytes – most commonly used
        long longNumber = 100000L;    // 8 bytes – large values

        float floatValue = 10.5f;     // 4 bytes – less precision
        double doubleValue = 99.99;   // 8 bytes – preferred for calculations

        char grade = 'A';             // 2 bytes – stores a character
        boolean isActive = true;      // true/false value

        System.out.println("=== " + appName + " ===");

        // Scanner for user input
        Scanner sc = new Scanner(System.in);

        // Accepting user input
        System.out.print("Enter first number: ");
        double num1 = sc.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = sc.nextDouble();

        // Conditional check for invalid input
        if (num2 == 0) {
            System.out.println("Division by zero is not allowed.");
        } else {

            // Arithmetic operations
            double sum = num1 + num2;
            double diff = num1 - num2;
            double product = num1 * num2;
            double division = num1 / num2;

            // Formatted output
            System.out.printf("Addition: %.2f%n", sum);
            System.out.printf("Subtraction: %.2f%n", diff);
            System.out.printf("Multiplication: %.2f%n", product);
            System.out.printf("Division: %.2f%n", division);
        }

        // Type Casting
        int castedValue = (int) doubleValue; // Explicit casting
        double implicitCast = intNumber;     // Implicit casting

        System.out.println("Explicit Casting (double → int): " + castedValue);
        System.out.println("Implicit Casting (int → double): " + implicitCast);

        sc.close();
    }
}
