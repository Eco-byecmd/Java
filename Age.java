import java.util.Scanner; // Import the Scanner class to take user input

public class Age {
    @SuppressWarnings("ConvertToTryWithResources") // Suppresses a warning about not using try-with-resources
    public static void main(String[] args) {
        // Create a Scanner object to read input from the user
        Scanner scanner = new Scanner(System.in);

        // Ask the user to enter the man's age
        System.out.print("Enter the man's age: ");
        int manAge = scanner.nextInt(); // Read the integer input for man's age

        // Calculate the wife's ideal age using the formula (man's age / 2) + 7
        double wifeAge = (manAge / 2.0) + 7;

        // Display the result formatted to one decimal place
        System.out.printf("The ideal age of the wife is: %.1f\n", wifeAge);
        
        // Close the Scanner to prevent resource leaks
        scanner.close();
    }
}