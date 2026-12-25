import java.util.Scanner;

/**
 * Helper class for safely reading and validating console input using Scanner.
 * Reading entire lines with nextLine() and parsing them prevents common Scanner
 * issues (like leftover newline characters) and handles invalid input types gracefully.
 */
public class InputHelper {
    private final Scanner scanner;

    /**
     * Creates an InputHelper using the provided Scanner.
     *
     * @param scanner Scanner instance reading from System.in
     */
    public InputHelper(Scanner scanner) {
        this.scanner = scanner;
    }

    /**
     * Reads a non-empty trimmed string from the user.
     * Keeps prompting until the user enters valid non-blank text.
     */
    public String readNonEmptyString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("  [Error] Input cannot be empty. Please try again.");
        }
    }

    /**
     * Reads an optional string from the user (may be blank to keep existing value).
     */
    public String readOptionalString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    /**
     * Reads an integer within the specified inclusive range.
     * Handles non-numeric input without crashing.
     */
    public int readIntInRange(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.printf("  [Error] Please enter a number between %d and %d.%n", min, max);
            } catch (NumberFormatException e) {
                System.out.println("  [Error] Invalid input. Please enter a whole number.");
            }
        }
    }

    /**
     * Reads a positive integer (greater than 0).
     */
    public int readPositiveInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value > 0) {
                    return value;
                }
                System.out.println("  [Error] Please enter a positive whole number greater than 0.");
            } catch (NumberFormatException e) {
                System.out.println("  [Error] Invalid input. Please enter a valid integer.");
            }
        }
    }

    /**
     * Reads an optional integer within [min, max].
     * Returns null if the user presses Enter without typing anything.
     */
    public Integer readOptionalIntInRange(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                return null;
            }
            try {
                int value = Integer.parseInt(input);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.printf("  [Error] Please enter a number between %d and %d, or press Enter to keep current value.%n", min, max);
            } catch (NumberFormatException e) {
                System.out.println("  [Error] Invalid input. Please enter a whole number, or press Enter to keep current value.");
            }
        }
    }

    /**
     * Reads a decimal number (double) within the specified inclusive range.
     * Used for validating marks between 0 and 100.
     */
    public double readDoubleInRange(String prompt, double min, double max) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                double value = Double.parseDouble(input);
                if (Double.isFinite(value) && value >= min && value <= max) {
                    return value;
                }
                System.out.printf("  [Error] Please enter a value between %.0f and %.0f.%n", min, max);
            } catch (NumberFormatException e) {
                System.out.println("  [Error] Invalid input. Please enter a numeric value.");
            }
        }
    }

    /**
     * Reads an optional decimal number within [min, max].
     * Returns null if the user presses Enter without typing anything.
     */
    public Double readOptionalDoubleInRange(String prompt, double min, double max) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                return null;
            }
            try {
                double value = Double.parseDouble(input);
                if (Double.isFinite(value) && value >= min && value <= max) {
                    return value;
                }
                System.out.printf("  [Error] Please enter a value between %.0f and %.0f, or press Enter to keep current value.%n", min, max);
            } catch (NumberFormatException e) {
                System.out.println("  [Error] Invalid input. Please enter a numeric value, or press Enter to keep current value.");
            }
        }
    }

    /**
     * Reads a yes/no confirmation from the user.
     *
     * @return true for "y" or "yes", false for "n" or "no"
     */
    public boolean readConfirmation(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("y") || input.equals("yes")) {
                return true;
            }
            if (input.equals("n") || input.equals("no")) {
                return false;
            }
            System.out.println("  [Error] Please enter 'y' for yes or 'n' for no.");
        }
    }
}
