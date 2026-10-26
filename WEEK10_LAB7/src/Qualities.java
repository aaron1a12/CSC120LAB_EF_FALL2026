import java.util.Scanner;

class Qualities {

    private static final Scanner keyboard = new Scanner(System.in);
    private static final String STOP_CHARACTER = ".";

    static void main(String[] args) {
        String line, qualities;
        line = "";
        qualities = "";

        System.out.println("WEEK 10 - LAB 7 QUALITIES");
        System.out.println("Please enter sentences, . line to end.");

        while (line.contains(STOP_CHARACTER) == false)
        {
            line = keyboard.nextLine();

            if (line.startsWith("I am "))
            {
                qualities += line.substring(5) + ", ";
            }
        }

        System.out.println("The qualities are " + qualities.substring(0, qualities.length()-2) + ".");

    }
} // end of Qualities class