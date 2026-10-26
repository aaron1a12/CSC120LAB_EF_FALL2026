import java.util.Scanner;

public class NitroxScuba {

    // declare the scanner for our user inputs
    public static Scanner keyboard = new Scanner(System.in);

    // Static variables
    public static final byte FEET_PER_ATM = 33;
    public static final double MAX_O2_PRESSURE = 1.4;
    public static final double CONTINGENCY_O2_PRESSURE = 1.6;

    public static double computePPO2(int depthInFeet, int percentageO2InGas) {
        /*
            2.1 Compute ambient pressure = (depth / 33) + 1
            2.2 oxygenPressure = ambientPressure * (double)percentageOxygenInGas / 100;
         */

        double ambientPressure = ((double)depthInFeet / (double)FEET_PER_ATM) + 1;
        double oxygenPressure = ambientPressure * (double)percentageO2InGas / 100;

        System.out.println("Ambient pressure                : " + ambientPressure);
        System.out.println("O2 pressure                     : " + oxygenPressure);

        return oxygenPressure;
    }

    public static void displayWarnings(double o2Pressure) {
        char oxygenGroup = (char)('A' + (int)(o2Pressure * 10));

        boolean exceedsMax = o2Pressure > MAX_O2_PRESSURE;
        boolean exceedsContingency = o2Pressure > CONTINGENCY_O2_PRESSURE;

        System.out.println("O2 group                        : " + oxygenGroup);
        System.out.println("Exceeds maximal O2 pressure     : " + exceedsMax);
        System.out.println("Exceeds contingency O2 pressure : " + exceedsContingency);
    }

    public static void main(String[] args) {
        System.out.println("WEEK 5 - LAB 3: Compute Dive Data");

        //
        // Get input data
        //

        // forward declarations
        int depth;
        int percentage;

        System.out.print("Enter depth and percentage O2   : ");

        depth = keyboard.nextInt();
        percentage = keyboard.nextInt();

        double partialPressure = computePPO2(depth, percentage);

        displayWarnings(partialPressure);

    } // end of main method


} // end of NitroxScuba
