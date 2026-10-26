import java.time.Year;
import java.util.Scanner;

public class Practice {

    private static Scanner keyboard = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("WEEK 2 - LAB 1 PRACTICE");

        // Declare variables
        String userInputName;
        int yearBorn;
        double gpa;
        int age;

        // Getting input from users and store their data to the variables
        System.out.println("What is your name?");
        userInputName = keyboard.nextLine();

        System.out.println("What year were you born?");
        yearBorn = keyboard.nextInt(); //Integer.parseInt(keyboard.nextLine());

        System.out.println("What is your GPA? ");
        gpa = keyboard.nextDouble();

        // Compute age
        age = Year.now().getValue() - yearBorn;

        // Display result to screen
        System.out.println("You are " + age + " years old.");
        System.out.println(userInputName + "'s GPA is " + gpa);
    }

}
