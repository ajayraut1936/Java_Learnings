package org.example.Java_Self_Learning.Phase3.core_java;

// Definition: A mechanism to handle runtime errors gracefully.
// Hierarchy: Throwable -> Error (System errors, not handled) & Exception (Can be handled)
// Exception Types:
// 1. Checked Exceptions: Must be handled at compile-time (e.g., IOException).
// 2. Unchecked Exceptions (Runtime): Not required to be handled (e.g., NullPointerException).

// Keywords:
// try: The block of code to be monitored for exceptions.
// catch: Catches and handles the exception.
// finally: Always executes, whether an exception occurred or not.
// throw: Manually throws an exception.
// throws: Declares that a method might throw an exception.

// Custom Exception
class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}

public class ExceptionHandlingConcept {
    public static void main(String[] args) {
        // --- 1. Checked vs Unchecked ---
        // Unchecked (Runtime)
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Unchecked Exception caught: " + e.getMessage());
        }

        // Checked (Compile-time) - The 'throws' keyword is used in the method signature
        try {
            checkAge(15);
        } catch (Exception e) {
            System.out.println("\nChecked Exception caught: " + e.getMessage());
        }

        // --- 2. throw and throws ---
        try {
            withdraw(1000, 500); // OK
            withdraw(1000, 1200); // Will throw exception
        } catch (InsufficientFundsException e) {
            System.out.println("\nCustom Exception caught: " + e.getMessage());
        } finally {
            System.out.println("Withdrawal attempt finished.");
        }
    }

    // 'throws' declares that this method can throw an exception
    public static void checkAge(int age) throws Exception {
        if (age < 18) {
            // 'throw' is used to manually throw an exception
            throw new Exception("Age must be 18 or older.");
        }
        System.out.println("Age is valid.");
    }

    // Method using a custom exception
    public static void withdraw(double balance, double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException("Insufficient funds to withdraw " + amount);
        }
        System.out.println("Withdrawal successful. New balance: " + (balance - amount));
    }
}
