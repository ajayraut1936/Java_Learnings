package org.example.Java_Self_Learning.Phase1.controlflow;

/**
 * IfElseDemo - Understanding if-else conditional statements
 *
 * Conditional statements allow you to execute blocks of code only if a condition is true.
 * Types:
 * 1. if statement
 * 2. if-else statement
 * 3. if-else if-else statement
 * 4. Nested if-else
 */
public class IfElseDemo {
    public static void main(String[] args) {
        System.out.println("===== IF-ELSE CONDITIONAL STATEMENTS =====\n");

        // ===== 1. SIMPLE IF STATEMENT =====
        System.out.println("1. SIMPLE IF STATEMENT");
        int age = 20;
        if (age >= 18) {
            System.out.println("   Age is " + age + " - You are an adult");
        }

        int score = 50;
        if (score >= 50) {
            System.out.println("   Score " + score + " - Passed the exam");
        }

        // ===== 2. IF-ELSE STATEMENT =====
        System.out.println("\n2. IF-ELSE STATEMENT");
        int marks = 35;
        if (marks >= 50) {
            System.out.println("   Marks: " + marks + " - PASS");
        } else {
            System.out.println("   Marks: " + marks + " - FAIL");
        }

        boolean isWeekend = true;
        if (isWeekend) {
            System.out.println("   It's weekend - Enjoy!");
        } else {
            System.out.println("   It's weekday - Go to work");
        }

        // ===== 3. IF-ELSE IF-ELSE STATEMENT =====
        System.out.println("\n3. IF-ELSE IF-ELSE STATEMENT");
        int studentMarks = 78;
        if (studentMarks >= 90) {
            System.out.println("   Marks: " + studentMarks + " - Grade: A+");
        } else if (studentMarks >= 80) {
            System.out.println("   Marks: " + studentMarks + " - Grade: A");
        } else if (studentMarks >= 70) {
            System.out.println("   Marks: " + studentMarks + " - Grade: B");
        } else if (studentMarks >= 60) {
            System.out.println("   Marks: " + studentMarks + " - Grade: C");
        } else if (studentMarks >= 50) {
            System.out.println("   Marks: " + studentMarks + " - Grade: D");
        } else {
            System.out.println("   Marks: " + studentMarks + " - Grade: F (FAIL)");
        }

        // ===== 4. GRADING SYSTEM EXAMPLE =====
        System.out.println("\n4. GRADING SYSTEM (MULTIPLE IF-ELSE IF)");
        int[] testMarks = {92, 85, 76, 65, 58, 40};
        for (int mark : testMarks) {
            String grade;
            if (mark >= 90) {
                grade = "A+ (Excellent)";
            } else if (mark >= 80) {
                grade = "A (Very Good)";
            } else if (mark >= 70) {
                grade = "B (Good)";
            } else if (mark >= 60) {
                grade = "C (Average)";
            } else if (mark >= 50) {
                grade = "D (Below Average)";
            } else {
                grade = "F (Fail)";
            }
            System.out.println("   Marks: " + mark + " -> " + grade);
        }

        // ===== 5. NESTED IF-ELSE =====
        System.out.println("\n5. NESTED IF-ELSE");
        int userAge = 25;
        boolean hasLicense = true;
        if (userAge >= 18) {
            System.out.println("   Age: " + userAge + " - Adult");
            if (hasLicense) {
                System.out.println("   License: " + hasLicense + " - Can drive");
            } else {
                System.out.println("   License: " + hasLicense + " - Cannot drive");
            }
        } else {
            System.out.println("   Age: " + userAge + " - Minor - Cannot drive");
        }

        // ===== 6. COMPLEX CONDITION EXAMPLE =====
        System.out.println("\n6. COMPLEX CONDITIONS");
        int income = 50000;
        int dependents = 2;
        boolean isStudent = false;

        if (income < 30000 && dependents > 0) {
            System.out.println("   Eligible for financial aid");
        } else if (income < 50000 || isStudent) {
            System.out.println("   Eligible for partial aid");
        } else {
            System.out.println("   Not eligible for aid");
        }

        // ===== 7. LOGIN SYSTEM EXAMPLE =====
        System.out.println("\n7. LOGIN SYSTEM EXAMPLE");
        String username = "admin";
        String password = "password123";
        String enteredUsername = "admin";
        String enteredPassword = "password123";

        if (enteredUsername.equals(username)) {
            if (enteredPassword.equals(password)) {
                System.out.println("   Login successful!");
            } else {
                System.out.println("   Invalid password!");
            }
        } else {
            System.out.println("   Username not found!");
        }

        // ===== 8. SHOPPING CART DISCOUNT EXAMPLE =====
        System.out.println("\n8. SHOPPING CART DISCOUNT");
        double cartTotal = 250.0;
        double discount = 0;

        if (cartTotal >= 500) {
            discount = cartTotal * 0.20;  // 20% discount
            System.out.println("   Total: " + cartTotal + " - Discount (20%): " + discount);
        } else if (cartTotal >= 300) {
            discount = cartTotal * 0.15;  // 15% discount
            System.out.println("   Total: " + cartTotal + " - Discount (15%): " + discount);
        } else if (cartTotal >= 100) {
            discount = cartTotal * 0.10;  // 10% discount
            System.out.println("   Total: " + cartTotal + " - Discount (10%): " + discount);
        } else {
            System.out.println("   Total: " + cartTotal + " - No discount");
        }
        System.out.println("   Final Total: " + (cartTotal - discount));

        // ===== 9. AGE CLASSIFICATION =====
        System.out.println("\n9. AGE CLASSIFICATION");
        int[] ages = {5, 12, 18, 30, 60, 80};
        for (int personAge : ages) {
            String ageGroup;
            if (personAge < 13) {
                ageGroup = "Child";
            } else if (personAge < 18) {
                ageGroup = "Teenager";
            } else if (personAge < 60) {
                ageGroup = "Adult";
            } else {
                ageGroup = "Senior";
            }
            System.out.println("   Age: " + personAge + " -> " + ageGroup);
        }

        // ===== 10. WEATHER EXAMPLE =====
        System.out.println("\n10. WEATHER RECOMMENDATION");
        int temperature = 25;
        String recommendation;

        if (temperature < 0) {
            recommendation = "Very cold - Wear heavy coat";
        } else if (temperature < 10) {
            recommendation = "Cold - Wear jacket";
        } else if (temperature < 20) {
            recommendation = "Cool - Wear sweater";
        } else if (temperature < 30) {
            recommendation = "Pleasant - Light clothing";
        } else {
            recommendation = "Hot - Wear light clothing and stay hydrated";
        }
        System.out.println("   Temperature: " + temperature + "°C");
        System.out.println("   " + recommendation);
    }
}

/*
 * EXPECTED OUTPUT:
 *
 * ===== IF-ELSE CONDITIONAL STATEMENTS =====
 *
 * 1. SIMPLE IF STATEMENT
 *    Age is 20 - You are an adult
 *    Score 50 - Passed the exam
 *
 * 2. IF-ELSE STATEMENT
 *    Marks: 35 - FAIL
 *    It's weekend - Enjoy!
 *
 * 3. IF-ELSE IF-ELSE STATEMENT
 *    Marks: 78 - Grade: B
 *
 * 4. GRADING SYSTEM (MULTIPLE IF-ELSE IF)
 *    Marks: 92 -> A+ (Excellent)
 *    Marks: 85 -> A (Very Good)
 *    Marks: 76 -> B (Good)
 *    Marks: 65 -> C (Average)
 *    Marks: 58 -> D (Below Average)
 *    Marks: 40 -> F (Fail)
 *
 * 5. NESTED IF-ELSE
 *    Age: 25 - Adult
 *    License: true - Can drive
 *
 * 6. COMPLEX CONDITIONS
 *    Not eligible for aid
 *
 * 7. LOGIN SYSTEM EXAMPLE
 *    Login successful!
 *
 * 8. SHOPPING CART DISCOUNT
 *    Total: 250.0 - Discount (10%): 25.0
 *    Final Total: 225.0
 *
 * 9. AGE CLASSIFICATION
 *    Age: 5 -> Child
 *    Age: 12 -> Child
 *    Age: 18 -> Adult
 *    Age: 30 -> Adult
 *    Age: 60 -> Senior
 *    Age: 80 -> Senior
 *
 * 10. WEATHER RECOMMENDATION
 *     Temperature: 25°C
 *     Pleasant - Light clothing
 */

