import java.util.Scanner;

public class FascinatingNumber {

    private static final Scanner keyboard = new Scanner(System.in);
    private static final int MAX_INTEGERS = 10;
    private static final int END_INDICATOR = 0;

    static void main(String[] args) {

        System.out.println("WEEK 7 - LAB 5: Fascinating numbers");

        int[] numbers = new int[MAX_INTEGERS];
        int count = getNumber(numbers);

        System.out.println("Count: " + count);

        for (int i = 0; i < count; i++) {

            int inputNumber = numbers[i];
            boolean inputNumberPrimeStatus = isPrime(inputNumber);
            boolean inputNumberFibonacciStatus = isFibonacci(inputNumber);

            if (inputNumberPrimeStatus && inputNumberFibonacciStatus) {
                System.out.println(inputNumber + " is a prime number and is a Fibonacci number");
            } else if (!inputNumberPrimeStatus && inputNumberFibonacciStatus) {
                System.out.println(inputNumber + " is not a prime number and is a Fibonacci number");
            } else if (inputNumberPrimeStatus && !inputNumberFibonacciStatus) {
                System.out.println(inputNumber + " is a prime number and is not a Fibonacci number");
            } else {
                System.out.println( inputNumber + " is not a prime number and is not a Fibonacci number");
            }
        }

    } // end of main method


    private static int getNumber(int[] givenArray) {

        System.out.print("Please enter the number, 0 to stop: ");

        int index = 0;

        do {
            givenArray[index] = keyboard.nextInt();
            index++;
        } while (givenArray[index-1] != END_INDICATOR && index < MAX_INTEGERS);

        return index-1;
    } // end of getNumber



    /*private static int getNumber(int[] givenArray) {
        int numberOfInput = 0;
        int inputNumber;

        System.out.print("Please enter the number, 0 to stop: ");

        do {
            inputNumber = keyboard.nextInt();
            givenArray[inputNumber] = inputNumber;
            numberOfInput++;
            System.out.println(inputNumber);

        } while (inputNumber != END_INDICATOR && numberOfInput < MAX_INTEGERS);

        return numberOfInput-2;
    } // end of getNumber*/

    /**
     * Test if a number is prime
     *
     * @param candidate The number being tested
     */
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

    /**
     * Test if a number is part of the Fibonacci sequence
     *
     * @param givenNumber The number being tested
     */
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


} // END of FascinatingNumber class
