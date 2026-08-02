package com.internship.calculator;

/**
 * Calculator
 * -----------
 * Contains the core arithmetic logic of the application.
 *
 * Each operation is implemented as its own dedicated method.
 * Keeping the arithmetic logic separate from the input/output
 * logic (see {@link Main}) follows the Single Responsibility
 * Principle and makes the class independently reusable and testable.
 */
public class Calculator {

    /** Small tolerance used only for informational purposes when comparing doubles. */
    private static final double EPSILON = 1e-9;

    /**
     * Adds two numbers.
     *
     * @param firstNumber  the first operand
     * @param secondNumber the second operand
     * @return the sum of the two numbers
     */
    public double add(double firstNumber, double secondNumber) {
        return firstNumber + secondNumber;
    }

    /**
     * Subtracts the second number from the first.
     *
     * @param firstNumber  the number to subtract from
     * @param secondNumber the number being subtracted
     * @return the difference of the two numbers
     */
    public double subtract(double firstNumber, double secondNumber) {
        return firstNumber - secondNumber;
    }

    /**
     * Multiplies two numbers.
     *
     * @param firstNumber  the first operand
     * @param secondNumber the second operand
     * @return the product of the two numbers
     */
    public double multiply(double firstNumber, double secondNumber) {
        return firstNumber * secondNumber;
    }

    /**
     * Divides the first number by the second.
     *
     * @param firstNumber  the dividend
     * @param secondNumber the divisor
     * @return the quotient of the two numbers
     * @throws DivisionByZeroException if {@code secondNumber} is zero,
     *                                  since division by zero is
     *                                  mathematically undefined.
     */
    public double divide(double firstNumber, double secondNumber) throws DivisionByZeroException {
        if (Math.abs(secondNumber) < EPSILON) {
            throw new DivisionByZeroException(
                    "Division by zero is not allowed. Please provide a non-zero second number.");
        }
        return firstNumber / secondNumber;
    }
}
