import java.util.Scanner;

/**
 * Helper methods any team can use. Provided: you do not need to change this
 * file.
 */
public class Utility {

    /** Throws an IllegalArgumentException if num is negative. */
    public static void validateNonNegative(int num) {
        if (num < 0) {
            throw new IllegalArgumentException("number cannot be negative: " + num);
        }
    }

    /** Throws an IllegalArgumentException if x is null, empty, or only spaces. */
    public static void validateNotNull(String x) {
        if (x == null || x.trim().isEmpty()) {
            throw new IllegalArgumentException("string cannot be null or empty: \"" + x + "\"");
        }
    }

    /**
     * Throws an IllegalArgumentException if obj is null.
     * Works for any object, including enum values and Type, Move, or StatusEffect
     * objects.
     */
    public static void validateNotNull(Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException("value cannot be null");
        }
    }

    /**
     * Throws an IllegalArgumentException if value is less than min or greater than
     * max.
     * Example: validateInRange(accuracy, 0.0, 1.0)
     */
    public static void validateInRange(double value, double min, double max) {
        if (value < min || value > max) {
            throw new IllegalArgumentException(
                    "value must be between " + min + " and " + max + ": " + value);
        }
    }

    /**
     * Asks the player for a whole number from min to max and keeps asking until
     * they type one.
     * Example: int choice = Utility.readChoice(input, 1, 3);
     */
    public static int readChoice(Scanner input, int min, int max) {
        while (true) {
            System.out.print("Enter a number from " + min + " to " + max + ": ");
            String line = input.nextLine().trim();
            try {
                int choice = Integer.parseInt(line);
                if (choice >= min && choice <= max) {
                    return choice;
                }
            } catch (NumberFormatException e) {
                // not a number; fall through and ask again
            }
            System.out.println("\"" + line + "\" is not a valid choice.");
        }
    }
}
