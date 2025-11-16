import java.text.DecimalFormat;
import java.util.Scanner;

public class Activity7 {

    public static void main(String[] args) { 
        Scanner input = new Scanner(System.in); 
        char repeat;

        do {
            lahat(input);

            System.out.print("\nDo you want to try again? (Y/N): "); 
            repeat= input.next().charAt(0);

        } while (repeat == 'Y' || repeat == 'y');

        System.out.println("\nThank you for using the program!");
        input.close();
}

    public static void lahat (Scanner input) {
        float num1, num2;
        DecimalFormat df = new DecimalFormat("#.##");
        System.out.print("Step 1: Enter first number: ");
        num1 = input.nextFloat();

        System.out.print("Step 2: Enter second number: ");
        num2 = input.nextFloat();
        System.out.println("\nStep 3: Choose an operation:");
        System.out.println("1. Addition (+)");
        System.out.println("2. Subtraction (-)");
        System.out.println("3. Multiplication (*)");
        System.out.println("4. Division (/)");
        System.out.print("Enter your choice (1-4): ");
        int choice = input.nextInt();

        float result = 0;
        String symbol = "";
        String operationName = "";
        boolean valid = true;

        switch (choice) {
    case 1:
        result = Addition(num1, num2);
        symbol = "+";
        operationName = "Addition";
        break;
    case 2:
        result = Subtraction(num1, num2);
        symbol = "-";
        operationName = "Subtraction";
        break;
    case 3:
        result = Multiplication(num1, num2);
        symbol = "*";
        operationName = "Multiplication";
        break;
    case 4:
        if (num2 == 0) {
            System.out.println("\nError: Cannot divide by zero.");
            valid = false;
        } else {
            result = Division(num1, num2);
            symbol = "/";
            operationName = "Division";
        }
        break;
    default:
        System.out.println("\nInvalid operation choice.");
        valid = false;
        }
    
        if (valid) {
            System.out.println("\nStep 4: Solve the problem");
            System.out.println("Operation: " + operationName);
            System.out.println("You entered: " + num1);
            System.out.println("Expression: " + num1 + " " + symbol + " " + num2);
            System.out.println("Calculation: " + num1 + " " + symbol + " " + num2);
            System.out.println("Formatted Result: " + df.format(result));
        }
    }

    // Operation methods
    public static float Addition (float num1, float num2) {
        return num1 + num2;
    }
    public static float Subtraction (float num1, float num2) {
        return num1 - num2;
    }
    public static float Multiplication (float num1, float num2) {
        return num1 * num2;
    }
    public static float Division (float num1, float num2) {
        return num1 / num2;
    }
}