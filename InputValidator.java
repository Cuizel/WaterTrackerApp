package goalsetting.utilities;

import java.util.Scanner;

/**
 * Utility class for safe console input using Scanner.
 * Prevents crashes when non-numeric input is entered for numbers.
 */
public class InputValidator {

    /**
     * Reads a valid integer within [min, max].
     */
    public static int readIntInRange(Scanner sc, String prompt, int min, int max) {
        int value;
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextInt()) {
                value = sc.nextInt();
                sc.nextLine(); // consume newline
                if (value >= min && value <= max) {
                    return value;
                } else {
                    System.out.println("Invalid choice. Please enter a number between " + min + " and " + max + ".");
                }
            } else {
                System.out.println("Invalid input. Please enter a valid integer.");
                sc.nextLine(); // discard invalid token
            }
        }
    }

    /**
     * Reads a positive double (> 0).
     */
    public static double readPositiveDouble(Scanner sc, String prompt) {
        double value;
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextDouble()) {
                value = sc.nextDouble();
                sc.nextLine(); // consume newline
                if (value > 0 && !Double.isNaN(value) && !Double.isInfinite(value)) {
                    return value;
                } else {
                    System.out.println("Invalid value. Number must be greater than zero.");
                }
            } else {
                System.out.println("Invalid input. Please enter a numeric value.");
                sc.nextLine(); // discard invalid token
            }
        }
    }

    /**
     * Reads a non-negative double (>= 0).
     */
    public static double readNonNegativeDouble(Scanner sc, String prompt) {
        double value;
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextDouble()) {
                value = sc.nextDouble();
                sc.nextLine(); // consume newline
                if (value >= 0 && !Double.isNaN(value) && !Double.isInfinite(value)) {
                    return value;
                } else {
                    System.out.println("Invalid value. Number cannot be negative.");
                }
            } else {
                System.out.println("Invalid input. Please enter a numeric value.");
                sc.nextLine(); // discard invalid token
            }
        }
    }

    /**
     * Reads a non-empty String.
     */
    public static String readNonEmptyString(Scanner sc, String prompt) {
        String input;
        while (true) {
            System.out.print(prompt);
            input = sc.nextLine();
            if (input != null && !input.trim().isEmpty()) {
                return input.trim();
            }
            System.out.println("Input cannot be empty. Please try again.");
        }
    }
}