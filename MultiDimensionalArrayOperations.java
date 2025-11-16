import java.util.Scanner;

public class MultiDimensionalArrayOperations {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int rows = 0, cols = 0;
        // Input rows and columns with validation
        while (true) {
            try {
                System.out.print("Enter number of rows: ");
                rows = Integer.parseInt(scanner.nextLine());
                System.out.print("Enter number of columns: ");
                cols = Integer.parseInt(scanner.nextLine());

                if (rows <= 0 || cols <= 0) {
                    System.out.println("Rows and columns must be positive integers. Please try again.");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter positive integers.");
            }
        }

        double[][] matrix = new double[rows][cols];

        // Input matrix elements
        System.out.println("Enter the elements of the matrix:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                while (true) {
                    try {
                        System.out.printf("Element [%d][%d]: ", i + 1, j + 1);
                        matrix[i][j] = Double.parseDouble(scanner.nextLine());
                        break;
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input. Please enter a number.");
                    }
                }
            }
        }

        // Menu loop
        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Addition (Sum of all elements)");
            System.out.println("2. Multiplication (Product of all elements)");
            System.out.println("3. Average of elements");
            System.out.println("4. Exit");
            System.out.print("Choose an option (1-4): ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    double sum = 0;
                    for (int i = 0; i < rows; i++) {
                        for (int j = 0; j < cols; j++) {
                            sum += matrix[i][j];
                        }
                    }
                    System.out.println("Sum of all elements: " + sum);
                    break;

                case "2":
                    double product = 1;
                    for (int i = 0; i < rows; i++) {
                        for (int j = 0; j < cols; j++) {
                            product *= matrix[i][j];
                        }
                    }
                    System.out.println("Product of all elements: " + product);
                    break;

                case "3":
                    double total = 0;
                    int totalElements = rows * cols;
                    for (int i = 0; i < rows; i++) {
                        for (int j = 0; j < cols; j++) {
                            total += matrix[i][j];
                        }
                    }
                    double average = totalElements > 0 ? total / totalElements : 0;
                    System.out.println("Average of elements: " + average);
                    break;

                case "4":
                    System.out.println("Exiting program.");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice. Please select from the menu.");
            }
        }
    }
}
