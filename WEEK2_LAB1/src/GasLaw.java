// Scanner for keyboard
import java.util.Scanner;

// class for calculating gas pressure
public class GasLaw {
    private static Scanner keyboard = new Scanner(System.in);

    // The gas constant in Joules/mole/K
    private static double GAS_CONSTANT = 8.3143;

    public static void main(String[] args) {
        // Input variables
        double volume, moles, temperature;

        // Final calculation to be displayed
        double pressure;

        // Populate variables with user input
        System.out.print("Enter volume, moles, temperature : ");
        volume = keyboard.nextDouble();
        moles = keyboard.nextDouble();
        temperature = keyboard.nextDouble();

        // Compute pressure
        pressure = moles * GAS_CONSTANT * temperature / volume;

        // Display pressure to user
        System.out.println("Pressure is " + pressure);
        
    } // end of main method

} // end of GasLaw class