import java.util.Scanner;

public class Practice {

    private static final Scanner keyboard = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("WEEK 8 - LAB 6 PRACTICE ARRAY");

        /*
        // Declare an array

        int[] houseNumbers = new int[4];

        // fill

        for (int index = 0; index < houseNumbers.length; index++) {
            System.out.print("At index " + index + ", enter a number: ");

            houseNumbers[index] = keyboard.nextInt();
        } // end of the for loop


        // Display
        int total = 0;
        for (int index = 0; index < houseNumbers.length; index++) {
            System.out.println("At index " + index + ", value: " + houseNumbers[index]);
            total = total + houseNumbers[index];

        }*/

        System.out.print("How many houses? ");
        int numberOfHouses = keyboard.nextInt();


        // Declare
        int [][] houseAges = new int[numberOfHouses][];

        // Fill
        for (int rowIndex = 0; rowIndex < houseAges.length; rowIndex++) {
            // ask for number of columns
            System.out.print("How people at row #" + rowIndex + "? ");
            int numberOfPeople = keyboard.nextInt();

            houseAges[rowIndex] = new int[numberOfPeople];

            // fill columns
            for (int columnIndex = 0; columnIndex < houseAges[rowIndex].length; columnIndex++) {
                System.out.print("At houseAges["+rowIndex+"]["+columnIndex+"], enter number: ");
                houseAges[rowIndex][columnIndex] = keyboard.nextInt();
            }

        } // end of outer for loop


        // Display
        for (int rowIndex = 0; rowIndex < houseAges.length; rowIndex++) {
            for (int columnIndex = 0; columnIndex < houseAges[rowIndex].length; columnIndex++) {
                System.out.println("houseAges["+rowIndex+"]["+columnIndex+"] = " + houseAges[rowIndex][columnIndex]);
            }

        } // end of outer for loop


    }
}
