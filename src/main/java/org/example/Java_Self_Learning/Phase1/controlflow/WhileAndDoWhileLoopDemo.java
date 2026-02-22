package org.example.Java_Self_Learning.Phase1.controlflow;

/**
 * WhileAndDoWhileLoopDemo - Understanding while and do-while loops
 *
 * While loop: Condition is checked first, then loop body executes
 * Do-While loop: Loop body executes first, then condition is checked
 */
public class WhileAndDoWhileLoopDemo {
    public static void main(String[] args) {
        System.out.println("===== WHILE AND DO-WHILE LOOPS =====\n");

        // ===== 1. SIMPLE WHILE LOOP =====
        System.out.println("1. SIMPLE WHILE LOOP");
        System.out.println("   Counting from 1 to 5:");
        int i = 1;
        while (i <= 5) {
            System.out.print(i + " ");
            i++;
        }
        System.out.println();

        // ===== 2. WHILE LOOP WITH SUM =====
        System.out.println("\n2. WHILE LOOP - CALCULATING SUM");
        int sum = 0;
        int num = 1;
        while (num <= 5) {
            sum += num;
            num++;
        }
        System.out.println("   Sum of 1 to 5: " + sum);

        // ===== 3. WHILE LOOP - DECREMENTING =====
        System.out.println("\n3. WHILE LOOP - REVERSE COUNTING");
        int count = 5;
        while (count > 0) {
            System.out.print(count + " ");
            count--;
        }
        System.out.println("\n   Blast Off!");

        // ===== 4. WHILE LOOP - USER INPUT SIMULATION =====
        System.out.println("\n4. WHILE LOOP - SIMULATING USER INPUT");
        int choice = 1;
        while (choice != 0) {
            System.out.println("   Choice: " + choice);
            choice--;
            if (choice == -1) choice = 0;  // Simulate stopping
        }
        System.out.println("   Exited loop");

        // ===== 5. WHILE LOOP - FINDING DIVISORS =====
        System.out.println("\n5. WHILE LOOP - FINDING DIVISORS");
        int number = 12;
        int divisor = 1;
        System.out.println("   Divisors of " + number + ":");
        while (divisor <= number) {
            if (number % divisor == 0) {
                System.out.print(divisor + " ");
            }
            divisor++;
        }
        System.out.println();

        // ===== 6. SIMPLE DO-WHILE LOOP =====
        System.out.println("\n6. SIMPLE DO-WHILE LOOP");
        System.out.println("   Counting from 1 to 5:");
        int j = 1;
        do {
            System.out.print(j + " ");
            j++;
        } while (j <= 5);
        System.out.println();

        // ===== 7. DO-WHILE LOOP - DIFFERENCE FROM WHILE =====
        System.out.println("\n7. DIFFERENCE: DO-WHILE EXECUTES AT LEAST ONCE");
        System.out.println("   Do-While with condition false:");
        int x = 10;
        do {
            System.out.println("   This will execute once (even though 10 > 5 is false)");
            // Actually condition is x <= 5, which is false for x=10
        } while (x <= 5);

        // ===== 8. DO-WHILE LOOP - MENU SYSTEM =====
        System.out.println("\n8. DO-WHILE LOOP - MENU SIMULATION");
        int menuChoice = 1;
        do {
            System.out.println("   Menu - Choice: " + menuChoice);
            menuChoice++;
            if (menuChoice > 3) break;
        } while (true);
        System.out.println("   Menu closed");

        // ===== 9. WHILE LOOP - MULTIPLYING UNTIL LIMIT =====
        System.out.println("\n9. WHILE LOOP - MULTIPLYING UNTIL LIMIT");
        int result = 1;
        int multiplier = 2;
        System.out.print("   Powers of 2: ");
        while (result <= 100) {
            System.out.print(result + " ");
            result *= multiplier;
        }
        System.out.println();

        // ===== 10. DO-WHILE LOOP - PASSWORD VALIDATION =====
        System.out.println("\n10. DO-WHILE LOOP - PASSWORD VALIDATION SIMULATION");
        int attempts = 0;
        String correctPassword = "password123";
        do {
            String enteredPassword = "wrongpass";
            if (attempts == 0) enteredPassword = "wrongpass";
            if (attempts == 1) enteredPassword = "stillwrong";
            if (attempts == 2) enteredPassword = "password123";

            System.out.println("   Attempt " + (attempts + 1) + ": " +
                (enteredPassword.equals(correctPassword) ? "Correct!" : "Wrong password, try again"));
            attempts++;
        } while (attempts < 3);  // Maximum 3 attempts

        // ===== 11. NESTED WHILE LOOPS =====
        System.out.println("\n11. NESTED WHILE LOOPS");
        System.out.println("   Multiplication table using while:");
        int row = 1;
        while (row <= 3) {
            int col = 1;
            while (col <= 3) {
                System.out.print((row * col) + "\t");
                col++;
            }
            System.out.println();
            row++;
        }

        // ===== 12. WHILE LOOP WITH BREAK =====
        System.out.println("\n12. WHILE LOOP WITH BREAK");
        System.out.println("   Finding first number divisible by 7:");
        int testNum = 1;
        while (true) {
            if (testNum % 7 == 0) {
                System.out.println("   Found: " + testNum);
                break;
            }
            testNum++;
        }

        // ===== 13. WHILE LOOP WITH CONTINUE =====
        System.out.println("\n13. WHILE LOOP WITH CONTINUE");
        System.out.println("   Skipping multiples of 3:");
        int val = 1;
        while (val <= 10) {
            if (val % 3 == 0) {
                val++;
                continue;
            }
            System.out.print(val + " ");
            val++;
        }
        System.out.println();

        // ===== 14. STRING REVERSAL WITH WHILE =====
        System.out.println("\n14. STRING REVERSAL WITH WHILE");
        String text = "JAVA";
        int len = text.length();
        System.out.println("   Original: " + text);
        System.out.print("   Reversed: ");
        while (len > 0) {
            len--;
            System.out.print(text.charAt(len));
        }
        System.out.println();

        // ===== 15. WHILE LOOP - FIBONACCI SEQUENCE =====
        System.out.println("\n15. WHILE LOOP - FIBONACCI SEQUENCE");
        System.out.println("   First 10 Fibonacci numbers:");
        int a = 0, b = 1;
        int count2 = 0;
        System.out.print("   ");
        while (count2 < 10) {
            System.out.print(a + " ");
            int temp = a + b;
            a = b;
            b = temp;
            count2++;
        }
        System.out.println();

        // ===== 16. DO-WHILE WITH VALIDATION =====
        System.out.println("\n16. DO-WHILE WITH INPUT VALIDATION");
        System.out.println("   Simulating age validation (accepts 18-65):");
        int age = 5;
        int validAttempt = 0;
        do {
            if (validAttempt == 0) age = 10;
            if (validAttempt == 1) age = 25;
            System.out.println("   Entered age: " + age + " - " +
                ((age >= 18 && age <= 65) ? "Valid" : "Invalid, enter again"));
            validAttempt++;
        } while ((age < 18 || age > 65) && validAttempt < 2);
    }
}

/*
 * EXPECTED OUTPUT:
 *
 * ===== WHILE AND DO-WHILE LOOPS =====
 *
 * 1. SIMPLE WHILE LOOP
 *    Counting from 1 to 5:
 *    1 2 3 4 5
 *
 * 2. WHILE LOOP - CALCULATING SUM
 *    Sum of 1 to 5: 15
 *
 * 3. WHILE LOOP - REVERSE COUNTING
 *    5 4 3 2 1
 *    Blast Off!
 *
 * 4. WHILE LOOP - SIMULATING USER INPUT
 *    Choice: 1
 *    Exited loop
 *
 * 5. WHILE LOOP - FINDING DIVISORS
 *    Divisors of 12:
 *    1 2 3 4 6 12
 *
 * 6. SIMPLE DO-WHILE LOOP
 *    Counting from 1 to 5:
 *    1 2 3 4 5
 *
 * 7. DIFFERENCE: DO-WHILE EXECUTES AT LEAST ONCE
 *    Do-While with condition false:
 *    This will execute once (even though 10 > 5 is false)
 *
 * 8. DO-WHILE LOOP - MENU SIMULATION
 *    Menu - Choice: 1
 *    Menu - Choice: 2
 *    Menu - Choice: 3
 *    Menu closed
 *
 * 9. WHILE LOOP - MULTIPLYING UNTIL LIMIT
 *    Powers of 2: 1 2 4 8 16 32 64
 *
 * 10. DO-WHILE LOOP - PASSWORD VALIDATION SIMULATION
 *     Attempt 1: Wrong password, try again
 *     Attempt 2: Wrong password, try again
 *     Attempt 3: Correct!
 *
 * 11. NESTED WHILE LOOPS
 *     Multiplication table using while:
 *     1	2	3
 *     2	4	6
 *     3	6	9
 *
 * 12. WHILE LOOP WITH BREAK
 *     Finding first number divisible by 7:
 *     Found: 7
 *
 * 13. WHILE LOOP WITH CONTINUE
 *     Skipping multiples of 3:
 *     1 2 4 5 7 8 10
 *
 * 14. STRING REVERSAL WITH WHILE
 *     Original: JAVA
 *     Reversed: AVAJ
 *
 * 15. WHILE LOOP - FIBONACCI SEQUENCE
 *     First 10 Fibonacci numbers:
 *     0 1 1 2 3 5 8 13 21 34
 *
 * 16. DO-WHILE WITH INPUT VALIDATION
 *     Simulating age validation (accepts 18-65):
 *     Entered age: 10 - Invalid, enter again
 *     Entered age: 25 - Valid
 */

