import java.io.BufferedReader;
import java.io.IOException;      
import java.io.InputStreamReader;   

public class ACTIVITY3_2 {
    public static void main(String[] args) throws IOException {
        // Create a BufferedReader object to read input from user
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        // Declare variables
        int length = 0, width = 0, area, perimeter;  // store dimensions, area, and perimeter
        boolean valid;  // helper variable to validate input
        String choice;  // store user choice (yes/no) to continue the loop

        // Outer loop → repeats until user says "no"
        do {
            // INPUT LENGTH
            do {
                valid = true;   // assume input is valid
                try {
                    System.out.print("Enter length: ");  // ask user for length
                    length = Integer.parseInt(reader.readLine());  // read and convert input to integer
                } catch (IOException | NumberFormatException e) {
                    // if input is invalid (not an integer), show error message
                    System.out.println("Invalid input. Please enter integer values.");
                    valid = false;  // set valid to false → repeat input
                }
            } while (!valid);  // repeat if input is invalid

            //  INPUT WIDTH 
            do {
                valid = true;   // assume input is valid
                try {
                    System.out.print("Enter width: ");  // ask user for width
                    width = Integer.parseInt(reader.readLine());  // read and convert input to integer
                } catch (IOException | NumberFormatException e) {
                    // if input is invalid (not an integer), show error message
                    System.out.println("Invalid input. Please enter integer values.");
                    valid = false;  // set valid to false → repeat input
                }
            } while (!valid);  // repeat if input is invalid

            // If length == width → compute area of square
            if (length == width) {
                area = length * width;   // formula: area = l * w
                System.out.println("Area = " + area);  // display result
            } 
            // Otherwise → compute perimeter of rectangle
            else {
                perimeter = 2 * (length + width);   // formula: perimeter = 2(l + w)
                System.out.println("Perimeter = " + perimeter);  // display result
            }

            // ASK TO CONTINUE
            System.out.print("Do you want to continue? (Yes/No): ");
            choice = reader.readLine();  // read user input (yes or no)

        } while (choice.equalsIgnoreCase("yes"));  // loop again if user types "yes"
    }
}
