import java.util.Scanner;

public class Activity6 {
    static Scanner sc = new Scanner(System.in);

    // ANSI color codes
    static String RESET = "\u001B[0m";
    static String RED = "\u001B[31m";
    static String YELLOW = "\u001B[33m";
    static String BLUE = "\u001B[34m";
    static String PURPLE = "\u001B[35m";
    static String CYAN = "\u001B[36m";

    // Method to input the first number
    public static double inputNum1() {
        System.out.print("Enter first number: ");
        return sc.nextDouble();
    }

    // Method to input the second number
    public static double inputNum2() {
        System.out.print("Enter second number: ");
        return sc.nextDouble();
    }

    // Addition
    public static double Add(double a, double b) {
        return a + b;
    }

    // Subtraction
    public static double Sub(double a, double b) {
        return a - b;
    }

    // Multiplication
    public static double Mul(double a, double b) {
        return a * b;
    }

    // Division
    public static double Div(double a, double b) {
        if (b == 0) {
            System.out.println(RED + "Error: Division by zero!" + RESET);
            return Double.NaN;
        }
        return a / b;
    }

    // Show steps
    public static void showSteps(String operation, double num1, double num2, double result) {
        System.out.println(YELLOW + "Step-by-step solution for " + operation + ":" + RESET);
        System.out.println(CYAN + "1. First number: " + num1);
        System.out.println("2. Second number: " + num2);
        System.out.println("3. Operation: " + operation);
        System.out.println("4. Result: " + result + RESET);
    }

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println(BLUE + "Choose from the following: " + RESET);
            System.out.println("[1] for Addition");
            System.out.println("[2] for Subtraction");
            System.out.println("[3] for Multiplication");
            System.out.println("[4] for Division");
            System.out.println("[5] for Exit");
            System.out.println("[6] for Help");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            double num1, num2, result;

            switch (choice) {
                case 1:
                    num1 = inputNum1();
                    num2 = inputNum2();
                    result = Add(num1, num2);
                    showSteps("Addition", num1, num2, result);
                    System.out.println(BLUE + "Result: " + result + RESET);
                    break;

                case 2:
                    num1 = inputNum1();
                    num2 = inputNum2();
                    result = Sub(num1, num2);
                    showSteps("Subtraction", num1, num2, result);
                    System.out.println(BLUE + "Result: " + result + RESET);
                    break;

                case 3:
                    num1 = inputNum1();
                    num2 = inputNum2();
                    result = Mul(num1, num2);
                    showSteps("Multiplication", num1, num2, result);
                    System.out.println(BLUE + "Result: " + result + RESET);
                    break;

                case 4:
                    num1 = inputNum1();
                    num2 = inputNum2();
                    result = Div(num1, num2);
                    showSteps("Division", num1, num2, result);
                    System.out.println(BLUE + "Result: " + result + RESET);
                    break;

                case 5:
                    // ASCII THANK YOU in colors
                    String[] T = {
                        "0000000",
                        "  000  ",
                        "  000  ",
                        "  000  ",
                        "  000  "
                    };
                    String[] H = {
                        "000 000",
                        "000 000",
                        "0000000",
                        "000 000",
                        "000 000"
                    };
                    String[] A = {
                        " 00000 ",
                        "000 000",
                        "000 000",
                        "0000000",
                        "000 000"
                    };
                    String[] N = {
                        "000 000",
                        "000 000",
                        "0000000",
                        "000 000",
                        "000 000"
                    };
                    String[] K = {
                        "000 000",
                        "000 00 ",
                        "00000  ",
                        "000 00 ",
                        "000 000"
                    };
                    String[] Y = {
                        "000 000",
                        "000 000",
                        " 00000 ",
                        "  000  ",
                        "  000  "
                    };
                    String[] O = {
                        " 00000 ",
                        "000 000",
                        "000 000",
                        "000 000",
                        " 00000 "
                    };
                    String[] U = {
                        "000 000",
                        "000 000",
                        "000 000",
                        "000 000",
                        " 00000 "
                    };

                    String[][] letters = {T, H, A, N, K, Y, O, U};
                    String[] colors = {RED, YELLOW, BLUE, PURPLE, CYAN, RED, YELLOW, BLUE};

                    System.out.println();
                    for (int row = 0; row < 5; row++) {
                        for (int i = 0; i < letters.length; i++) {
                            System.out.print(colors[i] + letters[i][row] + "  " + RESET);
                        }
                        System.out.println();
                    }

                    System.out.println(PURPLE + "\nExiting program. Goodbye!" + RESET);
                    break;

                case 6:
                    System.out.println(CYAN + "Help Menu:" + RESET);
                    System.out.println("[1] Addition: Adds two numbers.");
                    System.out.println("[2] Subtraction: Subtracts the second number from the first.");
                    System.out.println("[3] Multiplication: Multiplies two numbers.");
                    System.out.println("[4] Division: Divides the first number by the second.");
                    System.out.println("[5] Exit: Exits the program.");
                    break;

                default:
                    System.out.println(RED + "Invalid choice. Please try again." + RESET);
            }

            System.out.println();
        } while (choice != 5);
    }
}