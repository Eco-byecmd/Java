import java.util.Scanner;
public class Activity5 {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
java.util.Random rand = new java.util.Random(); System.out.print("Enter number of rows: "); int rows = sc.nextInt();
System.out.print("Enter number of columns: "); int cols = sc.nextInt();
int[][] arr = new int[rows][cols];
System.out.println("Choose input method: "); 
System.out.println("1. Manual input"); 
System.out.println("2. Randomize elements"); 
System.out.print("Enter your choice: "); 
int inputChoice = sc.nextInt();
switch (inputChoice) {
	case 1 -> {
		System.out.println("Enter elements of the array:"); 
		for (int i = 0; i < rows; i++) {
			for (int j = 0; j < cols; j++) {
				System.out.print("Element [" + i + "][" + j + "]: "); 
				arr[i][j] = sc.nextInt();
			}
		}
	}
	case 2 -> {
		System.out.println("Randomizing elements (range 0-99):");
		for (int i = 0; i < rows; i++) {
			for (int j = 0; j < cols; j++) {
				arr[i][j] = rand.nextInt(100);
				System.out.println("Element [" + i + "][" + j + "]: " + arr[i][j]);
			}
		}
	}
	default -> {
		System.out.println("Invalid choice. Defaulting to manual input."); 
		for (int i = 0; i < rows; i++) {
			for (int j = 0; j < cols; j++) {
				System.out.print("Element [" + i + "][" + j + "]: ");
				arr[i][j] = sc.nextInt();
			}
		}
	}
}
boolean running = true;
while (running) {
System.out.println("\nMenu: ");
System.out.println("1. Addition of elements");
System.out.println("2. Multiplication of elements");
System.out.println("3. Average of elements");
System.out.println("4. Exit");
System.out.print("Enter your choice: ");
int choice = sc.nextInt();
switch (choice) {
	case 1 -> {
		int sum = 0;
		for (int i = 0; i < rows; i++) {
			for (int j = 0; j < cols; j++) {
				sum += arr[i][j];
			}
		}
		System.out.println("Sum of elements: " + sum);
	}
	case 2 -> {
		int prod = 1;
		for (int i = 0; i < rows; i++) {
			for (int j = 0; j < cols; j++) {
				prod *= arr[i][j];
			}
		}
		System.out.println("Product of elements: " + prod);
	}
	case 3 -> {
		int total = 0;
		int count = rows * cols;
		for (int i = 0; i < rows; i++) {
			for (int j = 0; j < cols; j++) {
				total += arr[i][j];
			}
		}
		double avg = (double) total / count;
		System.out.println("Average of elements: " + avg);
	}
	case 4 -> {
		running = false;
		System.out.println("Exiting program.");
	}
	default -> System.out.println("Invalid choice. Please try again.");
	}
}
sc.close();
}
}