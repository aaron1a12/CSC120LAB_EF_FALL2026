import java.util.Scanner;

public class StreetPeople {

    private static final Scanner keyboard = new Scanner(System.in);

    private static void inputHouseNumbers(int[] houseNumbersArray) {
        for (int index = 0; index < houseNumbersArray.length; index++) {
            System.out.print("What is the next house number?    : ");
            houseNumbersArray[index] = keyboard.nextInt();
        }
    }

    private static void inputHouseAges(int[] houseNumbersArray, int[][] houseAgesArray) {
        // Fill
        for (int rowIndex = 0; rowIndex < houseNumbersArray.length; rowIndex++) {
            // ask for number of columns
            System.out.print("How many people live in number " + houseNumbersArray[rowIndex] + "? ");
            int numberOfPeople = keyboard.nextInt();

            houseAgesArray[rowIndex] = new int[numberOfPeople];

            // fill columns
            for (int columnIndex = 0; columnIndex < houseAgesArray[rowIndex].length; columnIndex++) {
                System.out.print("What is the age of person "+(columnIndex+1)+" : ");
                houseAgesArray[rowIndex][columnIndex] = keyboard.nextInt();
            }

        } // end of outer for loop
    }







    private static void inputHouseAges(int[] houseNumbersArray) {
    }

    static void main(String[] args) {

        System.out.println("WEEK - LAB 6 STREET PEOPLE");

        System.out.print("How many houses in the street?  : ");
        int[] houseNumbers = new int[ keyboard.nextInt() ];

        inputHouseNumbers(houseNumbers);

        int [][] houseAges = new int[houseNumbers.length][];
        inputHouseAges(houseNumbers, houseAges);

        // sum and display
        int streetTotal = 0;
        for (int houseIndex = 0; houseIndex < houseNumbers.length; houseIndex++) {
            int houseTotal = 0;

            for (int personIndex = 0; personIndex < houseAges[houseIndex].length; personIndex++) {
                houseTotal = + houseAges[houseIndex][personIndex];
            }

            System.out.println("House  has a total age of " + houseTotal);

            streetTotal += houseTotal;
        }

        System.out.println("Street has a total age of " + streetTotal);


    } // end of main


} // end of class
