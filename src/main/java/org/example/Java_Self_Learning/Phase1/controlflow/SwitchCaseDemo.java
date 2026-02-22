package org.example.Java_Self_Learning.Phase1.controlflow;

/**
 * SwitchCaseDemo - Understanding switch-case statements
 *
 * Switch statement is used when you have multiple conditions based on a single variable.
 * It's cleaner than multiple if-else if statements.
 * Types:
 * 1. Traditional switch with break
 * 2. Switch without break (fall-through)
 * 3. Switch with enum
 * 4. Switch expression (Java 14+)
 */
public class SwitchCaseDemo {

    // Enum for demonstration
    // Enums are a special data type that enables for a variable to be a set of predefined constants
    enum Day {
        MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
    }

    enum Season {
        SPRING, SUMMER, FALL, WINTER
    }

    public static void main(String[] args) {
        System.out.println("===== SWITCH-CASE STATEMENTS =====\n");

        // ===== 1. SIMPLE SWITCH WITH INTEGERS =====
        System.out.println("1. SIMPLE SWITCH WITH INTEGERS");
        int day = 3;
        switch (day) {
            case 1:
                System.out.println("   Day " + day + ": Monday");
                break;
            case 2:
                System.out.println("   Day " + day + ": Tuesday");
                break;
            case 3:
                System.out.println("   Day " + day + ": Wednesday");
                break;
            case 4:
                System.out.println("   Day " + day + ": Thursday");
                break;
            case 5:
                System.out.println("   Day " + day + ": Friday");
                break;
            case 6:
                System.out.println("   Day " + day + ": Saturday");
                break;
            case 7:
                System.out.println("   Day " + day + ": Sunday");
                break;
            default:
                System.out.println("   Day " + day + ": Invalid day");
        }

        // ===== 2. SWITCH WITH STRINGS =====
        System.out.println("\n2. SWITCH WITH STRINGS");
        String fruit = "apple";
        switch (fruit) {
            case "apple":
                System.out.println("   " + fruit + " - Color: Red");
                break;
            case "banana":
                System.out.println("   " + fruit + " - Color: Yellow");
                break;
            case "orange":
                System.out.println("   " + fruit + " - Color: Orange");
                break;
            case "grape":
                System.out.println("   " + fruit + " - Color: Purple");
                break;
            default:
                System.out.println("   " + fruit + " - Unknown fruit");
        }

        // ===== 3. SWITCH WITH ENUM =====
        System.out.println("\n3. SWITCH WITH ENUM");
        Day today = Day.FRIDAY;
        switch (today) {
            case MONDAY:
                System.out.println("   " + today + ": Start of work week");
                break;
            case TUESDAY:
            case WEDNESDAY:
            case THURSDAY:
                System.out.println("   " + today + ": Mid-week, keep going!");
                break;
            case FRIDAY:
                System.out.println("   " + today + ": Almost weekend!");
                break;
            case SATURDAY:
            case SUNDAY:
                System.out.println("   " + today + ": Weekend - Enjoy!");
                break;
        }

        // ===== 4. SWITCH WITHOUT BREAK (FALL-THROUGH) =====
        System.out.println("\n4. SWITCH WITHOUT BREAK (FALL-THROUGH)");
        System.out.println("   Warning: Forgetting break causes fall-through!");
        int grade = 2;
        switch (grade) {
            case 1:
                System.out.println("   Grade 1");
            case 2:
                System.out.println("   Grade 2");
            case 3:
                System.out.println("   Grade 3");
            default:
                System.out.println("   (Falls through all cases after match)");
        }

        // ===== 5. SWITCH EXPRESSION (Java 14+) =====
        System.out.println("\n5. SWITCH EXPRESSION (Java 14+)");
        int month = 5;
        String monthName = switch (month) {
            case 1 -> "January";
            case 2 -> "February";
            case 3 -> "March";
            case 4 -> "April";
            case 5 -> "May";
            case 6 -> "June";
            case 7 -> "July";
            case 8 -> "August";
            case 9 -> "September";
            case 10 -> "October";
            case 11 -> "November";
            case 12 -> "December";
            default -> "Invalid month";
        };
        System.out.println("   Month " + month + ": " + monthName);

        // ===== 6. CALCULATOR USING SWITCH =====
        System.out.println("\n6. CALCULATOR USING SWITCH");
        int num1 = 10;
        int num2 = 5;
        char operator = '+';
        int result = 0;
        boolean validOperation = true;

        switch (operator) {
            case '+':
                result = num1 + num2;
                break;
            case '-':
                result = num1 - num2;
                break;
            case '*':
                result = num1 * num2;
                break;
            case '/':
                if (num2 != 0) {
                    result = num1 / num2;
                } else {
                    System.out.println("   Error: Division by zero!");
                    validOperation = false;
                }
                break;
            case '%':
                result = num1 % num2;
                break;
            default:
                System.out.println("   Invalid operator: " + operator);
                validOperation = false;
        }
        if (validOperation) {
            System.out.println("   " + num1 + " " + operator + " " + num2 + " = " + result);
        }

        // ===== 7. SEASON CLASSIFICATION =====
        System.out.println("\n7. SEASON CLASSIFICATION WITH ENUM");
        Season currentSeason = Season.SUMMER;
        switch (currentSeason) {
            case SPRING:
                System.out.println("   " + currentSeason + ": Flowers bloom, weather gets warm");
                break;
            case SUMMER:
                System.out.println("   " + currentSeason + ": Hot, sunny days, vacation time");
                break;
            case FALL:
                System.out.println("   " + currentSeason + ": Leaves change, cooler weather");
                break;
            case WINTER:
                System.out.println("   " + currentSeason + ": Cold, snowy, holiday season");
                break;
        }

        // ===== 8. MULTIPLE CASE EXAMPLE =====
        System.out.println("\n8. MULTIPLE CASE EXAMPLE");
        int serviceLevel = 2;
        switch (serviceLevel) {
            case 1:
            case 2:
            case 3:
                System.out.println("   Service Level " + serviceLevel + ": Basic Support");
                break;
            case 4:
            case 5:
                System.out.println("   Service Level " + serviceLevel + ": Premium Support");
                break;
            case 6:
            case 7:
            case 8:
                System.out.println("   Service Level " + serviceLevel + ": VIP Support");
                break;
            default:
                System.out.println("   Service Level " + serviceLevel + ": Unknown");
        }

        // ===== 9. SWITCH EXPRESSION WITH MULTIPLE VALUES =====
        System.out.println("\n9. SWITCH EXPRESSION (Multiple values)");
        int score = 85;
        String feedback = switch (score / 10) {
            case 9, 10 -> "Excellent";
            case 8 -> "Very Good";
            case 7 -> "Good";
            case 6 -> "Fair";
            case 5 -> "Pass";
            default -> "Fail";
        };
        System.out.println("   Score: " + score + " -> " + feedback);

        // ===== 10. NESTED SWITCH =====
        System.out.println("\n10. NESTED SWITCH");
        int year = 2024;
        int monthInput = 12;
        int daysInMonth = 0;

        switch (monthInput) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                daysInMonth = 31;
                break;
            case 4: case 6: case 9: case 11:
                daysInMonth = 30;
                break;
            case 2:
                // Check if leap year
                if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
                    daysInMonth = 29;  // Leap year
                } else {
                    daysInMonth = 28;  // Non-leap year
                }
                break;
            default:
                System.out.println("   Invalid month: " + monthInput);
        }
        if (daysInMonth > 0) {
            System.out.println("   Year: " + year + ", Month: " + monthInput);
            System.out.println("   Days in month: " + daysInMonth);
        }
    }
}

/*
 * EXPECTED OUTPUT:
 *
 * ===== SWITCH-CASE STATEMENTS =====
 *
 * 1. SIMPLE SWITCH WITH INTEGERS
 *    Day 3: Wednesday
 *
 * 2. SWITCH WITH STRINGS
 *    apple - Color: Red
 *
 * 3. SWITCH WITH ENUM
 *    FRIDAY: Almost weekend!
 *
 * 4. SWITCH WITHOUT BREAK (FALL-THROUGH)
 *    Warning: Forgetting break causes fall-through!
 *    Grade 1
 *    Grade 2
 *    Grade 3
 *    (Falls through all cases after match)
 *
 * 5. SWITCH EXPRESSION (Java 14+)
 *    Month 5: May
 *
 * 6. CALCULATOR USING SWITCH
 *    10 + 5 = 15
 *
 * 7. SEASON CLASSIFICATION WITH ENUM
 *    SUMMER: Hot, sunny days, vacation time
 *
 * 8. MULTIPLE CASE EXAMPLE
 *    Service Level 2: Basic Support
 *
 * 9. SWITCH EXPRESSION (Multiple values)
 *    Score: 85 -> Very Good
 *
 * 10. NESTED SWITCH
 *     Year: 2024, Month: 12
 *     Days in month: 31
 */

