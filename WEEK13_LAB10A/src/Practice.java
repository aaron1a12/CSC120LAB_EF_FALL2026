import java.util.ArrayList;

public class Practice {
    static void main(String[] args) {

        ArrayList<String> myArrayStringList = new ArrayList<>(7);

        if (args.length > 0) {
            System.out.println("Cmd args found");

            for (int index = 0; index < args.length; index++) {
                //System.out.println("String at [" + index + "] = " + args[index]);

                myArrayStringList.add(args[index]);
            }

        } else {
            System.out.println("No cmd args");
        }

        // display

        System.out.println("Array list contents:");

        for (int index = 0; index < myArrayStringList.size(); index++) {
            System.out.println("String at [" + index + "] = " + myArrayStringList.get(index));
        }
    }
}
