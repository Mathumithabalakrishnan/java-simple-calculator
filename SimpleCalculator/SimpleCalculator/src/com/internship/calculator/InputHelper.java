package com.internship.calculator;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * InputHelper
 * -----------
 * Wraps a {@link Scanner} instance and centralizes all user-input
 * handling and validation for the application.
 *
 * Extracting input logic into its own class avoids duplicated
 * try/catch blocks scattered across {@link Main} and keeps the
 * main program flow clean and readable.
 */
public class InputHelper {

    private final Scanner scanner;

    public InputHelper(Scanner scanner) {
        this.scanner = scanner;
    }

    /**
     * Repeatedly prompts the user until a valid {@code double} is entered.
     *
     * @param prompt the message displayed to the user
     * @return a valid double value entered by the user
     */
    public double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String rawInput = scanner.nextLine().trim();
            try {
                return Double.parseDouble(rawInput);
            } catch (NumberFormatException exception) {
                System.out.println("Invalid number format. Please enter a numeric value (e.g., 12 or 3.5).");
            }
        }
    }

    /**
     * Repeatedly prompts the user until a valid menu choice (integer) is entered.
     *
     * @param prompt the message displayed to the user
     * @return a valid integer entered by the user
     */
    public int readMenuChoice(String prompt) {
        while (true) {
            System.out.print(prompt);
            String rawInput = scanner.nextLine().trim();
            try {
                return Integer.parseInt(rawInput);
            } catch (NumberFormatException exception) {
                System.out.println("Invalid input. Please enter a whole number corresponding to a menu option.");
            }
        }
    }
}
