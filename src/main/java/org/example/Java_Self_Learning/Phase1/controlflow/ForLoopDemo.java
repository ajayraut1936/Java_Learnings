package org.example.Java_Self_Learning.Phase1.controlflow;

/**
 * ForLoopDemo - Understanding for loops in Java
 *
 * For loops are used to execute a block of code multiple times.
 * Types:
 * 1. Traditional for loop
 * 2. Enhanced for loop (for-each)
 * 3. Nested for loops
 * 4. Labeled for loops
 * 5. Infinite for loops
 */
public class ForLoopDemo {
    public static void main(String[] args) {
        System.out.println("===== FOR LOOP DEMONSTRATIONS =====\n");

        // ===== 1. SIMPLE FOR LOOP =====
        System.out.println("1. SIMPLE FOR LOOP");
        System.out.println("   Printing numbers 1 to 10:");
        for (int i = 1; i <= 10; i++) {
            System.out.print("   " + i + " ");
        }
        System.out.println("\n");

        // ===== 2. FOR LOOP WITH DIFFERENT INCREMENTS =====
        System.out.println("2. FOR LOOP WITH DIFFERENT INCREMENTS");
        System.out.println("   Even numbers from 0 to 20:");
        for (int i = 0; i <= 20; i += 2) {
            System.out.print(i + " ");
        }
        System.out.println("\n   Odd numbers from 1 to 19:");
        for (int i = 1; i < 20; i += 2) {
            System.out.print(i + " ");
        }
        System.out.println("\n");

        // ===== 3. REVERSE FOR LOOP =====
        System.out.println("\n3. REVERSE FOR LOOP");
        System.out.println("   Counting down from 10 to 1:");
        for (int i = 10; i >= 1; i--) {
            System.out.print(i + " ");
        }
        System.out.println("\n");

        // ===== 4. MULTIPLICATION TABLE =====
        System.out.println("\n4. MULTIPLICATION TABLE");
        int number = 5;
        System.out.println("   Multiplication table of " + number + ":");
        for (int i = 1; i <= 10; i++) {
            System.out.println("   " + number + " x " + i + " = " + (number * i));
        }

        // ===== 5. NESTED FOR LOOPS =====
        System.out.println("\n5. NESTED FOR LOOPS");
        System.out.println("   Pattern (Rectangle):");
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // ===== 6. NESTED FOR LOOP - TRIANGLE PATTERN =====
        System.out.println("6. NESTED FOR LOOP - TRIANGLE PATTERN");
        System.out.println("   Triangle Pattern:");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // ===== 7. NESTED FOR LOOP - PYRAMID =====
        System.out.println("\n7. NESTED FOR LOOP - PYRAMID");
        System.out.println("   Number Pyramid:");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }

        // ===== 8. ENHANCED FOR LOOP (FOR-EACH) =====
        System.out.println("\n8. ENHANCED FOR LOOP (FOR-EACH)");
        int[] numbers = {10, 20, 30, 40, 50};
        System.out.println("   Array elements:");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();

        String[] fruits = {"Apple", "Banana", "Orange", "Mango"};
        System.out.println("   Fruits:");
        for (String fruit : fruits) {
            System.out.println("   - " + fruit);
        }

        // ===== 9. FOR LOOP WITH CONTINUE =====
        System.out.println("\n9. FOR LOOP WITH CONTINUE");
        System.out.println("   Skip even numbers (print only odd):");
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) {
                continue;  // Skip to next iteration
            }
            System.out.print(i + " ");
        }
        System.out.println();

        // ===== 10. FOR LOOP WITH BREAK =====
        System.out.println("\n10. FOR LOOP WITH BREAK");
        System.out.println("   Stop when number exceeds 5:");
        for (int i = 1; i <= 10; i++) {
            if (i > 5) {
                break;  // Exit the loop
            }
            System.out.print(i + " ");
        }
        System.out.println();

        // ===== 11. FINDING SUM AND AVERAGE =====
        System.out.println("\n11. FINDING SUM AND AVERAGE");
        int sum = 0;
        for (int i = 1; i <= 10; i++) {
            sum += i;
        }
        double average = sum / 10.0;
        System.out.println("   Sum of 1 to 10: " + sum);
        System.out.println("   Average: " + average);

        // ===== 12. FINDING MAXIMUM IN ARRAY =====
        System.out.println("\n12. FINDING MAXIMUM IN ARRAY");
        int[] values = {45, 23, 89, 12, 67, 34, 90, 56};
        int max = values[0];
        for (int value : values) {
            if (value > max) {
                max = value;
            }
        }
        System.out.println("   Array: ");
        for (int value : values) {
            System.out.print(value + " ");
        }
        System.out.println("\n   Maximum value: " + max);

        // ===== 13. FACTORIAL CALCULATION =====
        System.out.println("\n13. FACTORIAL CALCULATION");
        int n = 5;
        int factorial = 1;
        for (int i = 1; i <= n; i++) {
            factorial *= i;
        }
        System.out.println("   Factorial of " + n + " = " + factorial);

        // ===== 14. POWER CALCULATION =====
        System.out.println("\n14. POWER CALCULATION");
        int base = 2;
        int exponent = 5;
        int power = 1;
        for (int i = 0; i < exponent; i++) {
            power *= base;
        }
        System.out.println("   " + base + " ^ " + exponent + " = " + power);

        // ===== 15. NESTED FOR - MULTIPLICATION TABLE GRID =====
        System.out.println("\n15. NESTED FOR - MULTIPLICATION TABLE GRID");
        System.out.println("   Multiplication table (1-3 x 1-3):");
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                System.out.print((i * j) + "\t");
            }
            System.out.println();
        }

        // ===== 16. LABELED FOR LOOPS =====
        System.out.println("\n16. LABELED FOR LOOPS");
        System.out.println("   Breaking outer loop with label:");
        outerLoop:
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i == 2 && j == 2) {
                    System.out.println("   Breaking outer loop at i=" + i + ", j=" + j);
                    break outerLoop;
                }
                System.out.println("   i=" + i + ", j=" + j);
            }
        }

        // ===== 17. STAR PATTERN =====
        System.out.println("\n17. STAR PATTERNS");
        System.out.println("   Pattern 1 (Diamond):");
        for (int i = 1; i <= 5; i++) {
            for (int j = 5; j > i; j--) {
                System.out.print("  ");
            }
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}

/*
 * EXPECTED OUTPUT:
 *
 * ===== FOR LOOP DEMONSTRATIONS =====
 *
 * 1. SIMPLE FOR LOOP
 *    Printing numbers 1 to 10:
 *    1 2 3 4 5 6 7 8 9 10
 *
 * 2. FOR LOOP WITH DIFFERENT INCREMENTS
 *    Even numbers from 0 to 20:
 *    0 2 4 6 8 10 12 14 16 18 20
 *    Odd numbers from 1 to 19:
 *    1 3 5 7 9 11 13 15 17 19
 *
 * 3. REVERSE FOR LOOP
 *    Counting down from 10 to 1:
 *    10 9 8 7 6 5 4 3 2 1
 *
 * 4. MULTIPLICATION TABLE
 *    Multiplication table of 5:
 *    5 x 1 = 5
 *    5 x 2 = 10
 *    5 x 3 = 15
 *    5 x 4 = 20
 *    5 x 5 = 25
 *    5 x 6 = 30
 *    5 x 7 = 35
 *    5 x 8 = 40
 *    5 x 9 = 45
 *    5 x 10 = 50
 *
 * 5. NESTED FOR LOOPS
 *    Pattern (Rectangle):
 *    * * * * *
 *    * * * * *
 *    * * * * *
 *
 * 6. NESTED FOR LOOP - TRIANGLE PATTERN
 *    Triangle Pattern:
 *    *
 *    * *
 *    * * *
 *    * * * *
 *    * * * * *
 *
 * 7. NESTED FOR LOOP - PYRAMID
 *    Number Pyramid:
 *    1
 *    1 2
 *    1 2 3
 *    1 2 3 4
 *    1 2 3 4 5
 *
 * 8. ENHANCED FOR LOOP (FOR-EACH)
 *    Array elements:
 *    10 20 30 40 50
 *    Fruits:
 *    - Apple
 *    - Banana
 *    - Orange
 *    - Mango
 *
 * 9. FOR LOOP WITH CONTINUE
 *    Skip even numbers (print only odd):
 *    1 3 5 7 9
 *
 * 10. FOR LOOP WITH BREAK
 *     Stop when number exceeds 5:
 *     1 2 3 4 5
 *
 * 11. FINDING SUM AND AVERAGE
 *     Sum of 1 to 10: 55
 *     Average: 5.5
 *
 * 12. FINDING MAXIMUM IN ARRAY
 *     Array:
 *     45 23 89 12 67 34 90 56
 *     Maximum value: 90
 *
 * 13. FACTORIAL CALCULATION
 *     Factorial of 5 = 120
 *
 * 14. POWER CALCULATION
 *     2 ^ 5 = 32
 *
 * 15. NESTED FOR - MULTIPLICATION TABLE GRID
 *     Multiplication table (1-3 x 1-3):
 *     1	2	3
 *     2	4	6
 *     3	6	9
 *
 * 16. LABELED FOR LOOPS
 *     Breaking outer loop with label:
 *     i=1, j=1
 *     i=1, j=2
 *     i=1, j=3
 *     i=2, j=1
 *     Breaking outer loop at i=2, j=2
 *
 * 17. STAR PATTERNS
 *     Pattern 1 (Diamond):
 *           *
 *         * * *
 *       * * * * *
 *     * * * * * * *
 *   * * * * * * * * *
 */

