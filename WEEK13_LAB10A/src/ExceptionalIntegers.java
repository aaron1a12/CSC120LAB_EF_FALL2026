import java.util.ArrayList;

public class ExceptionalIntegers {

    public static void main(String[] args) {
        System.out.println("WEEK 13 - LAB 10: Exception Handling");

        ArrayList<Integer> integerArrayList = new ArrayList<>(7);

        for (int index = 0; index < args.length; index++) {
            try {
                integerArrayList.add(converter(args[index]));
            } catch(NumberFormatException e) {
                System.out.println("Catch block says the argument \""+ args[index] +"\" is ignored because " + args[index]);
            }
        }

    } // end of main method

    private static Integer converter(String givenString) throws NumberFormatException {
        Integer result = null;

        result = Integer.parseInt(givenString);
        System.out.println("Converter method says integer OK - " + givenString);

        return result;
    }

} // end of ExceptionalIntegers class
