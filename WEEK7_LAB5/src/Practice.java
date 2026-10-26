import java.util.Scanner;

public class Practice {

    public static final Scanner keyboard = new Scanner(System.in);
    public static final int MAX_ARRAY_SIZE = 3;



    static void main(String[] args) {

        System.out.println("WEEK 7 - LAB 5 PRACTICE");
        /*
        int inputNUmber = 7;
        boolean inputNumberPrimeStatus = isPrime(inputNUmber);
        boolean inputNumberFibonacciStatus = isFibonacci(inputNUmber);

        if (inputNumberPrimeStatus && inputNumberFibonacciStatus) {
            System.out.println(inputNUmber + " is a prime number and is a Fibonacci number");
        } else if (!inputNumberPrimeStatus && inputNumberFibonacciStatus) {
            System.out.println(inputNUmber + " is not a prime number and is a Fibonacci number");
        } else if (inputNumberPrimeStatus && !inputNumberFibonacciStatus) {
            System.out.println(inputNUmber + " is a prime number and is not a Fibonacci number");
        } else {
            System.out.println( inputNUmber + " is not a prime number and is not a Fibonacci number");
        }
        */

        int[] givenArray = new int[MAX_ARRAY_SIZE];

        System.out.println("Enter a number: ");

        for (int index = 0; index < givenArray.length; index++) {
            int inputNUmber = keyboard.nextInt();

            givenArray[index] = inputNUmber;
        } // END OF for loop

        // Lets show the content of the array

        for (int index = 0; index < givenArray.length; index++) {
            System.out.println("At index " + index + ": the value is " + givenArray[index]);
        } // END OF for loop

    } // END OF MAIN

    private static boolean isPrime(long candidate) {

        long divisor = 2;

        while (divisor <= Math.sqrt(candidate)) {
            if (candidate % divisor == 0) {
                //System.out.println(candidate + " is divisible by " + divisor);
                return(false);
            }
            divisor++;
        }
        return(true);
    } // END OF isPrime

    private static boolean isFibonacci(int givenNumber) {

        int previous = 0;
        int current = 1;
        int next;

        for (int index = 0; index < givenNumber; index++) {
            next = previous + current;
            previous = current;
            current = next;

            if (current == givenNumber) {
                return true;
            }
        } // END of for loop

        return false;

    } // END OF isFibonacci

} // END OF Practice class
