package org.example.OwnPractice.Variables;

public class Operator {

    // main method
    public static void main(String[] args) {

        // define some interger variable with some value
        int a = 10;
        int b = 20;

        // arithmetic operator
        System.out.println("Arithmetic Operators:");
        System.out.println(

                "a + b = " + (a + b) + "\n" +
                "a - b = " + (a - b) + "\n" +
                "a * b = " + (a * b) + "\n" +
                "a / b = " + (a / b) + "\n" +
                "a % b = " + (a % b)
        );

        // comparison operator
        System.out.println("\nComparison Operators:");
        System.out.println(
                "a == b: " + (a == b) + "\n" +
                "a != b: " + (a != b) + "\n" +
                "a > b: " + (a > b) + "\n" +
                "a < b: " + (a < b) + "\n" +
                "a >= b: " + (a >= b) + "\n" +
                "a <= b: " + (a <= b)
        );
    }
}
