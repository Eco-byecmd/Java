import java.util.Scanner;

public class AdditionFlow {

    // Function for addition
    public static double Addition(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) throws InterruptedException {
        Scanner input = new Scanner(System.in);

        // Step 1: Declare variables
        double num1, num2;

        // Step 2: Input numbers
        System.out.print("Enter first number: ");
        num1 = input.nextDouble();

        System.out.print("Enter second number: ");
        num2 = input.nextDouble();

        // Step 3: Compute and display the sum
        double sum = Addition(num1, num2);
        System.out.println("The sum is " + sum);

        // Step 4: Output the sum added to itself
        System.out.println("The sum added to itself is " + (sum + sum));

        // Step 5: Ask if user wants to see the PASABOG
        System.out.print("\nDo you want to see PASABOG code? (yes/no): ");
        String answer = input.next().toLowerCase();

        if (answer.equals("yes")) {
            System.out.println("\nPreparing PASABOG... 💣💻\n");
            Thread.sleep(1000);

            // Countdown
            for (int i = 3; i > 0; i--) {
                System.out.println("💥 " + i + "...");
                Thread.sleep(1000);
            }

            System.out.println("\n💥💥💥 BOOM!!! 💥💥💥\n");
            Thread.sleep(500);

            // Explosion ASCII Art
            System.out.println("@@@@@@@@@@@@@&&&&&&&&&@@&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&@&&&&&&&@@@@@@@@@@@@@@");
            System.out.println("@@@@@@@@@@@@@@@@@@@@&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&@@@@&@@@@@@@@@@@@@@@");
            System.out.println("@@@@@@@@@@@@@@@@@@@&&&&&&&&&&&&&&%&&&&&&&%&&&%&&&&&&&&&&&&&&&@@@&@@@@@@@@@@@@@@@");
            System.out.println("@@@@@@@@@@@@@@@@@&&&&&&&&&&&&&&,... ..,,,,,,.,. #%%&&&&&&&&&&&&&@@@@@@@@@@@@@@@@");
            System.out.println("@@@@@@@@@@@@@@&&&&&&&&&&&&&%%.,.          .,,..,,.. &%&&&&&&&&&&&&&&&@@@@@@@@@@@");
            System.out.println("@@@@@@@&@@@@@&&&&&&&&&&,.,,,,,                     ,, .&%&&&&&&&&&&&&@@@@@@@@@@@");
            System.out.println("@@@@@@@@@@@@&&&&&&&&&& ,,,.                ,. .      .,,%%&&&&&&&&&&&&@@@@&@@@@@");
            System.out.println("@@@@@@@@@@&&&&&&&&&&# ,. ,,,,,,,,*,**********,****.(/((,.%&&&&&&&&&&&@@@@@@@@@@@");
            System.out.println("@@@@@@@@@&&@@&&&&%,,***************************,,,,****//*&&&&&&&&&&&&&@&@@@@@@@");
            System.out.println("@@@@@@@@@&&&&&&&&/(/*//((((###((.....,...*/////(,,*,,*****(&&&&&&%&&&&&&&@@@@@@@");
            System.out.println("@@@@@@@@@&&&&&&&%//(((((######....(/((((((((#(%%%%%%#//**%%%&&&&&&&&&&&&@@@@@@@@");
            System.out.println("@@@@@@@@&&&&&&&&&&&%#######(/.%#(#######%%%%%%%%%%%%%//%%%%%&&&&&&&&&&&&@@@@@@@@");
            System.out.println("@@@@@@@@@@@&&&&&&&&%###(////*//(///////////((/*//***(&%%%%%&&&&&&&&&&&@&@@&@@@@@");
            System.out.println("@@@@@@&@@@&&&&&&&&&&&&&%%%%%######%%#(((###(#%%%%%%%%%%%%%&&&&&&&&&&&@&(%@@@@@@@");
            System.out.println("@@@@@@@@@&&&&&&&&&&&&&&&%%%%%%%%&&%(((#/*#%%%%%%%%%%%%%%&&&&&&&&&&&&&&&&&@@@@@@@");
            System.out.println("@@@@@@@@@&&&&&&&&&&&&&&&&&%%%%%%%%%%#,/(*%%%%%%%%%%%%%&&&&&&&&&&&&&&&&&@@@@@@@@@");
            System.out.println("%%&@@@@@@&&&%&&&&&&&&&&&&&&&&%%%%%#///,.*,%%%%%%%%%%&&&&&&&&&&&&&&&&&&&&@@@@@@&%");
            System.out.println("%%%&@%%%%%%%%%##****&&&*/&%&&(#&((#/****(,/%%%%&&&&&&&&%&%%&&&**//%%%%%%%%%&@&%%");
            System.out.println("#%%%%%%%%%%%%&&%####%%%%#%/***/#%(%% *(*(*.#%%%%****/*/*****%####%%&&&%%%%%%%%%%");
            System.out.println("#%%##%&%##%####%#%####%%####(//%%%%%//(///*,(##%##///#%#%%%####%##%######%&%####");
            System.out.println("%%%%#####%%##%%%%%%%%%&%%###%&%%%%%%%%%%%%%%%%##%%%%%%%#%%%%%%%%%%%#%#%#########");
            System.out.println("%%%%%%%##(((/////////////////(////////////////////////(///////////////((##%%%%%%");
            System.out.println("#((//*******************************////////*******************************//(##");
            System.out.println(",,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,*,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,");
            System.out.println("\n🔥 Nuclear PASABOG complete! 💻💥😎");
        } else {
            System.out.println("\nNo PASABOG this time 😄");
        }

        input.close();
    }
}