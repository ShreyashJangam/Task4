package org.studyeasy;

/**
 * ModularCalculator
 * Demonstrates method design, overloading, exception handling,
 * pass-by-value, and modular coding practices in Java.
 */
public class Main {

    public static void main(String[] args) {

        // Testing integer operations
        System.out.println("Addition (int): " + add(10, 5));
        System.out.println("Subtraction (int): " + subtract(10, 5));
        System.out.println("Multiplication (int): " + multiply(10, 5));

        try {
            System.out.println("Division (int): " + divide(10, 0));
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Testing double operations (method overloading)
        System.out.println("\nAddition (double): " + add(10.5, 5.2));
        System.out.println("Division (double): " + divide(10.5, 2.0));

        // Pass-by-value demonstration
        int number = 20;
        System.out.println("\nBefore method call: " + number);
        modifyValue(number);
        System.out.println("After method call: " + number);
    }

    /**
     * Adds two integers
     */
    public static int add(int a, int b) {
        return a + b;
    }

    /**
     * Adds two double values (Overloaded method)
     */
    public static double add(double a, double b) {
        return a + b;
    }

    /**
     * Subtracts two integers
     */
    public static int subtract(int a, int b) {
        return a - b;
    }

    /**
     * Multiplies two integers
     */
    public static int multiply(int a, int b) {
        return a * b;
    }

    /**
     * Divides two integers
     * @throws ArithmeticException if divisor is zero
     */
    public static int divide(int a, int b) {
        validateDivisor(b);
        return a / b;
    }

    /**
     * Divides two double values (Overloaded method)
     */
    public static double divide(double a, double b) {
        validateDivisor(b);
        return a / b;
    }

    /**
     * Utility method to validate divisor
     */
    private static void validateDivisor(double divisor) {
        if (divisor == 0) {
            throw new ArithmeticException("Division by zero is not allowed");
        }
    }

    /**
     * Demonstrates pass-by-value behavior
     */
    public static void modifyValue(int value) {
        value = value + 10;
        System.out.println("Inside method: " + value);
    }
}
