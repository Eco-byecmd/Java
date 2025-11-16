import java.util.Scanner;

public class Activity5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Ask for rows and columns
        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();

        System.out.print("Enter number of columns: ");
        int cols = sc.nextInt();

        // Create the 2D array
        int[][] arr = new int[rows][cols];

        // Input elements
        System.out.println("Enter elements of the array:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print("Element [" + i + "][" + j + "]: ");
                arr[i][j] = sc.nextInt();
            }
        }

        // Show menu
        System.out.println("\nChoose an operation:");
        System.out.println("1. Addition (Sum of elements)");
        System.out.println("2. Multiplication (Product of elements)");
        System.out.println("3. Average of elements");
        System.out.println("4. Reverse Rows");
        System.out.println("5. Reverse Columns");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        // Initialize variables
        int sum = 0;
        long prod = 1;  
        int count = rows * cols; 

        // Compute sum and product
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                sum += arr[i][j];
                prod *= arr[i][j];
            }
        }

        // Process menu choice
        switch (choice) {
            case 1:
                System.out.println("Sum of elements = " + sum);
                break;
            case 2:
                System.out.println("Product of elements = " + prod);
                break;
            case 3:
                double avg = (double) sum / count;
                System.out.println("Average of elements = " + avg);
                break;
            case 4:
                System.out.println("Array with reversed rows:");
                for (int i = 0; i < rows; i++) {
                    for (int j = cols - 1; j >= 0; j--) {
                        System.out.print(arr[i][j] + " ");
                    }
                    System.out.println();
                }
                break;
            case 5:
                System.out.println("Array with reversed columns:");
                for (int i = rows - 1; i >= 0; i--) {
                    for (int j = 0; j < cols; j++) {
                        System.out.print(arr[i][j] + " ");
                    }
                    System.out.println();
                }
                break;
            default:
                System.out.println("Invalid choice!");
        }

        sc.close();
    }
}