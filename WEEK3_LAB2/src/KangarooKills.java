import  java.util.Scanner;

public class KangarooKills {

    // declare the scanner for our user inputs
    public static Scanner keyboard = new Scanner(System.in);

    // declare some important constants
    public static final double ROAD_WIDTH = 0.01;
    public static final double KILL_PROBABILITY = 1.47;

    public static void main(String[] args) {

        System.out.println("WEEK 3 - LAB 2: KANGAROO KILLS");

        //
        // Get input data
        //

        System.out.println("Enter side of square in km : ");
        double squareSideLength = keyboard.nextDouble();

        System.out.println("Enter roads length in km : ");
        double roadLength = keyboard.nextDouble();

        System.out.println("Enter number of kangaroos : ");
        int kangarooCount = keyboard.nextInt();

        //
        // Calculate
        //

        double squareArea = squareSideLength * squareSideLength;
        double kangarooDensity = kangarooCount / squareArea;
        double roadArea = ROAD_WIDTH * roadLength;

        // Real estimate.
        double killsTemporary = kangarooDensity * roadArea * KILL_PROBABILITY;

        // Extract whole part and decimals
        // [whole part (kills)] + [decimal (injuries)]
        int kills = (int)(killsTemporary);
        int injuries = (int)(Math.ceil(killsTemporary % 1));

        //
        // Output
        //

        System.out.println("Expected number of kills : " + kills);
        System.out.println("Expected number of injuries : " + injuries);

    } // end of main method

} // end of KangarooKills class
