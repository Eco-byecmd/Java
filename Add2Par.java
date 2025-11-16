import java.util.Scanner;

public class Add2Par
{
	//private static float num1, num2;

    public static void main(String[] args)
    {
    	// If two numeric command-line arguments are provided, use them.
    	// Otherwise fall back to interactive input.
    	if (args.length >= 2) {
    		try {
    			float a = Float.parseFloat(args[0]);
    			float b = Float.parseFloat(args[1]);
    			System.out.println("The sum is " + Addition(a,b));
    			System.out.println("The double sum (sum * 2) is " + (Addition(a,b) * 2));
    		} catch (NumberFormatException ex) {
    			System.out.println("Invalid command-line arguments; falling back to interactive input.");
    			lahat();
    		}
    	} else {
    		lahat(); // interactive
    	}
    }
    	public static void lahat() // methods with no parameter
    	{
				Scanner input = new Scanner(System.in);
		    	float num1, num2;

		        System.out.println("\n5Input two numbers (separated by space or newline):");
		        try {
				    num1 = input.nextFloat();
				    num2 = input.nextFloat();

				    // print a single sum and a clarified "double sum" message
				    System.out.println("\nThe sum is " + Addition(num1,num2));
				    System.out.println("\nThe double sum (sum * 2) is " + (Addition(num1,num2) * 2));
		        } catch (java.util.InputMismatchException ex) {
				    System.out.println("\nInvalid input: please enter valid numbers (e.g. 2 3 or 2.5 3.1).");
		        } finally {
				    // close the scanner since the program terminates after this
				    input.close();
		        }
    	}
			
    		public static float Addition(float num1, float num2) // methods with two paramenters with data type
    		{
        		//float sum; // long cut version
        		//sum = num1 + num2;
        		//System.out.println("\nThe sum is " + sum);
        		//return sum;
        		return num1 + num2; //short cut
    		}
}