import java.util.Scanner;

/** Line-oriented console input helpers that never mix nextInt with nextLine. */
public class InputHelper {
    /** Prompts repeatedly until an integer in the inclusive range is entered. */
    public static int readInt(Scanner in, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            System.out.flush();
            String line = in.nextLine().trim();

            try {
                int number = Integer.parseInt(line);

                if (number >= min && number <= max) {
                    return number;
                }

                System.out.println("Please enter a number from " + min + " to " + max + ".");
            }
            catch (NumberFormatException exception) {
                System.out.println("That is not a whole number. Please try again.");
            }
        }
    }

    /** Prompts for an entire line and returns it without surrounding spaces. */
    public static String readLine(Scanner in, String prompt) {
        System.out.print(prompt);
        System.out.flush();
        return in.nextLine().trim();
    }
}
