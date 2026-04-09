//  Important:
//      - This exception 'InputMismatchException' only requires import because,
//        it's in the 'java.util' package.
//      - Java does not import '.util' packages automatically.
//      - Other exceptions doesn't require import because, they are in 'java.lang' package.
//      - Java automatically import '.lang' packages.
//      - These all exceptions are 'unchecked exceptions' and occurs at 'Run-time'.

import java.util.InputMismatchException;
import java.util.Scanner;


// +======================================+
// |       InputMismatchException         |
// +======================================+
//      - happens when gives an invalid input

public class expHandling {
    public static void main (String [] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter a number: ");
            int num = sc.nextInt();         // input requires an 'Integer' value

            System.out.println(num);

        }catch (InputMismatchException e) {
            System.out.println("\nInput mismatch. Use a 'Integer value'");   // prints user-friendly message
            System.out.println("Error: " + e.getMessage());                  // prints only the error message
            System.out.println("Error details: " + e);                       // prints detailed error message
        }
        System.out.println("\nExecution continue..");   // shows programme is still running
        sc.close();
    }

}



// +======================================+
// |    ArrayIndexOutOfBoundsException    |
// +======================================+
//      - happens when trying to access invalid index

class expHandling_01 {
    public static void main (String [] args) {
        int [] numbers = {1, 44, 4, 54};

        try {
            System.out.println("Trying to access invalid index: " + numbers[4]); // trying to access invalid index

        }catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("\nTrying to access invalid index");
            System.out.println("Error: " + e.getMessage());
            System.out.println("Exception details: " + e);
        }
        System.out.println("\nExecution continues..");
    }
}



// +======================================+
// |        NumberFormatException         |
// +======================================+
//      - happens when trying to convert 'String' into 'integer'
//      - not string number (like '23') into integer

class expHandling_02 {
    public static void main (String[] args) {

        try {
            Integer.parseInt("abc");    // tying to convert string into integer

        }catch (NumberFormatException e) {
            System.out.println("\nCan not convert 'String' into 'Integer'..");
            System.out.println("Error: " + e.getMessage());
            System.out.println("Error details: " + e);
        }
        System.out.println("\nExecution continues..");
    }
}



// +======================================+
// |   StringIndexOutOfBoundsException    |
// +======================================+
//      - happens when trying to access invalid index in a 'String'

class expHandling_03 {
    public static void main (String[] args) {

        try {
            String s = "abc";       // all characters = 3

            System.out.println(s.charAt(10));       // trying to print 10th character

        }catch (StringIndexOutOfBoundsException e) {
            System.out.println("\nTrying to access invalid index..");
            System.out.println("Error: " + e.getMessage());
            System.out.println("Error details: " + e);
        }
        System.out.println("\nExecution continues..");
    }
}



// +======================================+
// |         NullPointerException         |
// +======================================+
//      - happens when trying to access a variable that set to null

class expHandling_04 {
    public static void main (String [] args) {

        try {
            String s = null;

            System.out.println(s.length());      // trying to print the length of the string..

        }catch (NullPointerException e) {
            System.out.println("\nCan not access. Reference set to 'NULL'..");
            System.out.println("Error: " + e.getMessage());
            System.out.println("Error details: " + e);
        }
        System.out.println("\nExecution continues..");
    }
}



// +======================================+
// |         ArithmeticException          |
// +======================================+
//      - happens when tying to do illegal arithmetic operation (like divide by 'zero')

class expHandling_05 {
    public static void main (String[] args) {

        try {
            System.out.println("Value: " + 5/0);    // 5 ÷ 0

        }catch (ArithmeticException e) {
            System.out.println("\nCannot divisible by 'Zero'..");
            System.out.println("Error: " + e.getMessage());
            System.out.println("Error details: " + e);
        }
        System.out.println("\nExecution continues..");
    }
}
