import java.awt.BorderLayout;
import java.util.Scanner;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class ACTIVITY4 extends JFrame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int rows = scanner.nextInt();
        if (rows > 10) rows = 10;
        if (rows < 1) rows = 1;


        System.out.print("Enter number of columns: ");
        int cols = scanner.nextInt();
        if (cols > 10) cols = 10;
        if (cols < 1) cols = 1;

        
        int[][] arr = new int[rows][cols];

        System.out.print("Do you want to randomize the numbers? (y/n): ");
        scanner.nextLine(); 
        String randomize = scanner.nextLine();

        if (randomize.equalsIgnoreCase("y")) {
           
            java.util.Random rand = new java.util.Random();
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    arr[i][j] = rand.nextInt(100);
                }
            }
            System.out.println("Randomized array generated.");
        } else {
            
            System.out.println("Enter the elements of the array: ");
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    System.out.print("Element [" + i + "][" + j + "]: ");
                    arr[i][j] = scanner.nextInt();
                }
            }
        }
        
       
        System.out.println("\nArray as table:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(arr[i][j] + "\t");
            }
            System.out.println();
        }

        System.out.println("\nElements by index location:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.println("Element at [" + i + "][" + j + "] = " + arr[i][j]);
            }
        }
        System.out.print("Do you want to nut? (Y/n): ");
        String choice = scanner.nextLine().toLowerCase();

        if (choice.equals("y")) {
            String[] A = {
                "   OOO   ",
                "  O   O  ",
                "  OOOOO  ",
                "  O   O  ",
                "  O   O  "
            };
            String[] M = {
                "  O   O  ",
                "  OO OO  ",
                "  O O O  ",
                "  O   O  ",
                "  O   O  "
            };
            String[] B = {
                "  OOOO   ",
                "  O   O  ",
                "  OOOO   ",
                "  O   O  ",
                "  OOOO   "
            };
            String[] T = {
                "  OOOOO  ",
                "    O    ",
                "    O    ",
                "    O    ",
                "    O    "
            };
            String[] U = {
                "  O   O  ",
                "  O   O  ",
                "  O   O  ",
                "  O   O  ",
                "   OOO   "
            };
            String[] K = {
                "  O   O  ",
                "  O  O   ",
                "  OOO    ",
                "  O  O   ",
                "  O   O  "
            };

            // Put together AMBATUKAM
            String[][] letters = {A, M, B, A, T, U, K, A, M};

            // Print line by line
            System.out.println();
            for (int row = 0; row < 5; row++) {
                for (String[] letter : letters) {
                    System.out.print(letter[row] + "   ");
                }
                System.out.println();
            }
        } else {
            System.out.println("Okay, no nut today.");
    try {
        ACTIVITY4 frame = new ACTIVITY4();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ImageIcon icon = new ImageIcon("C:/Users/ludwi/Downloads/ambatukam.jpeg");
        if (icon.getIconWidth() == -1) {
            throw new java.io.IOException("Image file not found or invalid");
        }
        frame.setSize(400, 300);
        frame.setVisible(true);
    } catch (Exception e) {
        System.err.println("Error: " + e.getMessage());  // Prints to console
        JLabel errorLabel = new JLabel("Failed to load image: " + e.getMessage());
        ACTIVITY4 frame = new ACTIVITY4();
        frame.add(errorLabel, BorderLayout.CENTER);
        frame.setSize(400, 300);
        frame.setVisible(true);
    }
    }

        scanner.close();
    }
}