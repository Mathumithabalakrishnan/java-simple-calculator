package com.internship.calculator;

import java.util.Scanner;

/**
 * Main
 * ----
 * Entry point of the Simple Calculator console application.
 *
 * Responsibilities of this class are intentionally limited to:
 *   1. Displaying the menu.
 *   2. Reading the user's choice and operands (via {@link InputHelper}).
 *   3. Delegating the actual arithmetic to {@link Calculator}.
 *   4. Displaying results / errors and looping until the user exits.
 *
 * This separation of concerns keeps main() short and readable while
 * the "real" logic lives in focused, single-purpose classes.
 *
 * Menu options:
 *   1. Addition
 *   2. Subtraction
 *   3. Multiplication
 *   4. Division
 *   5. Exit
 */
public class Main {

    // Menu option constants improve readability compared to raw magic numbers
    // in the switch-case statement below.
    private static final int OPTION_ADD = 1;
    private static final int OPTION_SUBTRACT = 2;
    private static final int OPTION_MULTIPLY = 3;
    private static final int OPTION_DIVIDE = 4;
    private static final int OPTION_EXIT = 5;

    public static void main(String[] args) {
        // try-with-resources ensures the Scanner is closed automatically
        // when the program finishes, even if an unexpected error occurs.
        try (Scanner scanner = new Scanner(System.in)) {
            InputHelper inputHelper = new InputHelper(scanner);
            Calculator calculator = new Calculator();

            System.out.println("=================================================");
            System.out.println("      WELCOME TO THE SIMPLE JAVA CALCULATOR      ");
            System.out.println("=================================================");

            boolean keepRunning = true;

            while (keepRunning) {
                displayMenu();
                int userChoice = inputHelper.readMenuChoice("Enter your choice (1-5): ");

                if (userChoice == OPTION_EXIT) {
                    keepRunning = false;
                    System.out.println("\nThank you for using the Simple Calculator. Goodbye!");
                    continue;
                }

                if (!isValidOperationChoice(userChoice)) {
                    System.out.println("\nInvalid choice! Please select a number between 1 and 5.\n");
                    continue;
                }

                processOperation(userChoice, inputHelper, calculator);
            }
        } catch (Exception unexpectedError) {
            // A final safety net for any unforeseen runtime error, ensuring
            // the program never crashes with a raw, user-unfriendly stack trace.
            System.out.println("An unexpected error occurred: " + unexpectedError.getMessage());
        }
    }

    /**
     * Prints the operation menu to the console.
     */
    private static void displayMenu() {
        System.out.println("-------------------------------------------------");
        System.out.println("Select an operation:");
        System.out.println("  1. Addition (+)");
        System.out.println("  2. Subtraction (-)");
        System.out.println("  3. Multiplication (*)");
        System.out.println("  4. Division (/)");
        System.out.println("  5. Exit");
        System.out.println("-------------------------------------------------");
    }

    /**
     * Checks whether the given choice corresponds to a valid arithmetic operation.
     *
     * @param choice the menu option entered by the user
     * @return true if the choice maps to a supported operation
     */
    private static boolean isValidOperationChoice(int choice) {
        return choice >= OPTION_ADD && choice <= OPTION_DIVIDE;
    }

    /**
     * Reads two operands from the user and performs the operation
     * corresponding to the given menu choice, displaying the result.
     *
     * @param choice       the validated menu choice (1-4)
     * @param inputHelper  helper used to safely read numeric input
     * @param calculator   the calculator instance performing the operation
     */
    private static void processOperation(int choice, InputHelper inputHelper, Calculator calculator) {
        double firstNumber = inputHelper.readDouble("Enter the first number: ");
        double secondNumber = inputHelper.readDouble("Enter the second number: ");

        try {
            double result;
            String operationSymbol;

            switch (choice) {
                case OPTION_ADD:
                    result = calculator.add(firstNumber, secondNumber);
                    operationSymbol = "+";
                    break;

                case OPTION_SUBTRACT:
                    result = calculator.subtract(firstNumber, secondNumber);
                    operationSymbol = "-";
                    break;

                case OPTION_MULTIPLY:
                    result = calculator.multiply(firstNumber, secondNumber);
                    operationSymbol = "*";
                    break;

                case OPTION_DIVIDE:
                    result = calculator.divide(firstNumber, secondNumber);
                    operationSymbol = "/";
                    break;

                default:
                    // Unreachable because isValidOperationChoice() already filters
                    // invalid values, but included to satisfy exhaustive switch practice.
                    throw new IllegalStateException("Unsupported operation choice: " + choice);
            }

            System.out.printf("%nResult: %.2f %s %.2f = %.2f%n%n",
                    firstNumber, operationSymbol, secondNumber, result);

        } catch (DivisionByZeroException divisionError) {
            System.out.println("\nError: " + divisionError.getMessage() + "\n");
        }
    }
}
