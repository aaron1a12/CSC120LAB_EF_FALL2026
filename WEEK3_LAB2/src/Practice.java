import java.util.Scanner;

public class Practice {

    private static Scanner keyboard = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("WEEK 3 - LAB 2 PRACTICE");

        System.out.println("Enter a number: ");
        double inputValueFromUser = keyboard.nextDouble();

        System.out.println("The value is " +  inputValueFromUser);

        int theWholePartValue = (int)(inputValueFromUser);
        double theDecimalPartValue = inputValueFromUser % 1;

        double test = inputValueFromUser - theWholePartValue;

        System.out.println(theDecimalPartValue);
        System.out.println(test);

        System.out.println(   (int)Math.ceil(theDecimalPartValue) );

    } // end of main method

} // end of practice class
