package com.internship.calculator;

/**
 * Custom checked exception thrown when a division operation
 * is attempted with a divisor equal to zero.
 *
 * A dedicated exception class (instead of relying on the built-in
 * {@link ArithmeticException}) makes the calculator's error handling
 * explicit, self-documenting, and easy to extend in the future
 * (e.g. logging, custom error codes, etc.).
 */
public class DivisionByZeroException extends Exception {

    public DivisionByZeroException(String message) {
        super(message);
    }
}
