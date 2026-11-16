import java.util.Scanner;

public class DiamondsApp {
    private static final Scanner keyboard = new Scanner(System.in);

    public static void main(String[] args) {
        Girl girl;
        Diamond newDiamond;
        int carats;
        double value;

        System.out.print("Enter the name of the girl: ");
        String name = keyboard.next();

        girl = new Girl(name);
        System.out.println(girl);

        do {
            System.out.print("Enter carats and value: ");
            carats = keyboard.nextInt();
            value = keyboard.nextDouble();

            if (carats > 0) {
                newDiamond = new Diamond(carats, value);

                if (girl.giveDiamond(newDiamond)) {
                    System.out.println("Woohoo, the girl took the diamond");
                } else {
                    System.out.println("Aaargh, the diamond was rejected ");
                }
            }

            System.out.println(girl);
        } while (carats > 0);
    }
}
