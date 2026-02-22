package org.example.Java_Self_Learning.Phase1;

/**
 * OperatorsDemo - Understanding All Java Operators
 *
 * Java Operations
 * ---------------------------------
 * Java operators are symbols that perform operations on variables and values.
 * Operations in Java are actions performed on data (variables, constants, objects).
 * They are grouped into categories based on their functionality.
 *

 * ---------------------------------
 * 1. Arithmetic Operations
 * ---------------------------------
 * +   (Addition)        // Adds two values // example: 10 + 3 results in 13
 * -   (Subtraction)     // Subtracts one value from another // example: 10 - 3 results in 7
 * *   (Multiplication)  // Multiplies two values // example: 10 * 3 results in 30
 * /   (Division)        // Divides one value by another // example: 10 / 3 results in 3 (integer division truncates decimal)
 * %   (Modulus)         // Returns remainder of division // example: 10 % 3 results in 1

 * ---------------------------------
 * 2. Relational Operations
 * ---------------------------------
 * ==  (Equal to)        // Checks if two values are equal // example: x = 5 → x == 5 is true
 * !=  (Not equal to)    // Checks if two values are not equal // example: x = 5 → x != 3 is true
 * >   (Greater than)    // Checks if left value is greater // example: x = 5 → x > 3 is true
 * <   (Less than)       // Checks if left value is smaller // example: x = 5 → x < 3 is false
 * >=  (Greater or equal)// Checks if left value is greater or equal // example: x = 5 → x >= 5 is true
 * <=  (Less or equal)   // Checks if left value is smaller or equal // example: x = 5 → x <= 5 is true

 * ---------------------------------
 * 3. Logical Operations
 * ---------------------------------
 * &&  (Logical AND)     // True if both conditions are true
 * ||  (Logical OR)      // True if at least one condition is true
 * !   (Logical NOT)     // Inverts the condition (true → false, false → true)

 * ---------------------------------
 * 4. Bitwise Operations
 * ---------------------------------
 * &   (Bitwise AND)     // Example: 5 & 3 → 1 // how it works: 0101 & 0011 = 0001
 * |   (Bitwise OR)      // Example: 5 | 3 → 7 // how it works: 0101 | 0011 = 0111
 * ^   (Bitwise XOR)     // Example: 5 ^ 3 → 6 // how it works: 0101 ^ 0011 = 0110
 * ~   (Bitwise NOT)     // Example: ~5 → -6 // how it works: ~0101 = 1010 (in two's complement, this represents -6)
 * <<  (Left shift)      // Example: 8 << 2 → 32 // (left shift fills with zeros)//
 * >>  (Right shift)     // Example: 8 >> 2 → 2 // (right shift fills with sign bit for signed integers)//
 * >>> (Unsigned shift)  // Example: 8 >>> 2 → 2 // (unsigned right shift fills with zeros) // Note: >>> is used for shifting bits in unsigned integers

 * ---------------------------------
 * 5. Assignment Operations
 * ---------------------------------
 * =   (Assign)          // Example: int x = 10
 * +=  (Add and assign)  // Example: x = 10 → x += 5 → x = 15 // (x = x + 5)
 * -=  (Subtract assign) // Example: x = 10 → x -= 5 → x = 5
 * *=  (Multiply assign) // Example: x = 10 → x *= 2 → x = 20
 * /=  (Divide assign)   // Example: x = 10 → x /= 2 → x = 5
 * %=  (Modulus assign)  // Example: x = 10 → x %= 3 → x = 1

 * ---------------------------------
 * 6. Unary Operations
 * ---------------------------------
 * +   (Unary plus)      // Example: +5 → 5
 * -   (Unary minus)     // Example: -5 → -5
 * ++  (Increment)       // Example: x = 5 → x++ → 6 (post vs pre increment differs)
 * --  (Decrement)       // Example: x = 5 → x-- → 4 (post vs pre decrement differs)

 * ---------------------------------
 * 7. Ternary Operation
 * ---------------------------------
 * ?:  (Conditional operator)
 * Syntax: condition ? value_if_true : value_if_false
 * Example: int max = (a > b) ? a : b;

 * ---------------------------------
 * 8. Type Casting Operations
 * ---------------------------------
 * Implicit casting (widening)   // Smaller type → larger type
 * Example: int i = 10; double d = i;  // automatic conversion
 * Explicit casting (narrowing)  // Larger type → smaller type
 * Example: double d = 10.5; int i = (int)d;  // manual conversion

 */
public class OperatorsDemo {
    public static void main(String[] args) {
        System.out.println("===== JAVA OPERATORS DEMONSTRATION =====\n");

        // ===== 1. ARITHMETIC OPERATORS =====
        System.out.println("1. ARITHMETIC OPERATORS");
        int a = 20, b = 10;
        System.out.println("   a = " + a + ", b = " + b);
        System.out.println("   Addition (a + b): " + (a + b));          // 30
        System.out.println("   Subtraction (a - b): " + (a - b));       // 10
        System.out.println("   Multiplication (a * b): " + (a * b));    // 200
        System.out.println("   Division (a / b): " + (a / b));          // 2
        System.out.println("   Modulus (a % b): " + (a % b));           // 0

        // Division with different types
        System.out.println("   Integer Division (20 / 3): " + (20 / 3));      // 6
        System.out.println("   Float Division (20.0 / 3): " + (20.0 / 3));    // 6.666...

        // ===== 2. COMPARISON OPERATORS =====
        System.out.println("\n2. COMPARISON OPERATORS");
        System.out.println("   a = " + a + ", b = " + b);
        System.out.println("   a == b: " + (a == b));      // false
        System.out.println("   a != b: " + (a != b));      // true
        System.out.println("   a > b: " + (a > b));        // true
        System.out.println("   a < b: " + (a < b));        // false
        System.out.println("   a >= b: " + (a >= b));      // true
        System.out.println("   a <= b: " + (a <= b));      // false

        // ===== 3. LOGICAL OPERATORS =====
        System.out.println("\n3. LOGICAL OPERATORS");
        boolean x = true, y = false;
        System.out.println("   x = " + x + ", y = " + y);
        System.out.println("   x && y (AND): " + (x && y));   // false
        System.out.println("   x || y (OR): " + (x || y));    // true
        System.out.println("   !x (NOT): " + (!x));           // false
        System.out.println("   !y (NOT): " + (!y));           // true

        // Logical operator truth tables
        System.out.println("\n   Truth Table for AND (&&):");
        System.out.println("   true && true = " + (true && true));      // true
        System.out.println("   true && false = " + (true && false));    // false
        System.out.println("   false && true = " + (false && true));    // false
        System.out.println("   false && false = " + (false && false));  // false

        System.out.println("\n   Truth Table for OR (||):");
        System.out.println("   true || true = " + (true || true));      // true
        System.out.println("   true || false = " + (true || false));    // true
        System.out.println("   false || true = " + (false || true));    // true
        System.out.println("   false || false = " + (false || false));  // false

        // ===== 4. BITWISE OPERATORS =====
        System.out.println("\n4. BITWISE OPERATORS");
        int num1 = 5;      // Binary: 0101
        int num2 = 3;      // Binary: 0011
        System.out.println("   num1 = " + num1 + " (Binary: 0101)");
        System.out.println("   num2 = " + num2 + " (Binary: 0011)");
        System.out.println("   num1 & num2 (AND): " + (num1 & num2));           // 1 (0001)
        System.out.println("   num1 | num2 (OR): " + (num1 | num2));           // 7 (0111)
        System.out.println("   num1 ^ num2 (XOR): " + (num1 ^ num2));          // 6 (0110)
        System.out.println("   ~num1 (NOT): " + (~num1));                      // -6
        System.out.println("   num1 << 1 (Left Shift): " + (num1 << 1));       // 10
        System.out.println("   num1 >> 1 (Right Shift): " + (num1 >> 1));      // 2

        // ===== 5. ASSIGNMENT OPERATORS =====
        System.out.println("\n5. ASSIGNMENT OPERATORS");
        int num = 10;
        System.out.println("   Initial value: " + num);
        num += 5;
        System.out.println("   After += 5: " + num);     // 15 // num = num + 5
        num -= 3;
        System.out.println("   After -= 3: " + num);     // 12
        num *= 2;
        System.out.println("   After *= 2: " + num);     // 24
        num /= 4;
        System.out.println("   After /= 4: " + num);     // 6
        num %= 4;
        System.out.println("   After %= 4: " + num);     // 2

        // ===== 6. INCREMENT AND DECREMENT OPERATORS =====
        System.out.println("\n6. INCREMENT AND DECREMENT OPERATORS");
        int counter = 10;
        System.out.println("   counter = " + counter);
        System.out.println("   counter++: " + counter++);     // Post-increment (returns 10, then increments)
        System.out.println("   counter after post-increment: " + counter);  // 11
        System.out.println("   ++counter: " + ++counter);     // Pre-increment (increments, then returns)
        System.out.println("   counter: " + counter);         // 12

        System.out.println("   counter--: " + counter--);     // Post-decrement
        System.out.println("   counter after post-decrement: " + counter);  // 11
        System.out.println("   --counter: " + --counter);     // Pre-decrement
        System.out.println("   counter: " + counter);         // 10

        // ===== 7. TERNARY OPERATOR =====
        System.out.println("\n7. TERNARY OPERATOR (condition ? valueIfTrue : valueIfFalse)");
        int age = 20;
        String status = (age >= 18) ? "Adult" : "Minor";
        System.out.println("   Age: " + age);
        System.out.println("   Status: " + status);           // Adult

        int marks = 75;
        String result = (marks >= 50) ? "Pass" : "Fail";
        System.out.println("   Marks: " + marks);
        System.out.println("   Result: " + result);           // Pass

        // Nested ternary
        String grade = (marks >= 90) ? "A" : (marks >= 75) ? "B" : (marks >= 50) ? "C" : "F";
        System.out.println("   Grade: " + grade);             // B

        // ===== 8. OPERATOR PRECEDENCE =====
        System.out.println("\n8. OPERATOR PRECEDENCE");
        int result1 = 10 + 5 * 2;      // Multiplication first: 10 + 10 = 20
        int result2 = (10 + 5) * 2;    // Addition first: 15 * 2 = 30
        System.out.println("   10 + 5 * 2 = " + result1);
        System.out.println("   (10 + 5) * 2 = " + result2);

        // ===== 9. INSTANCEOF OPERATOR =====
        System.out.println("\n9. INSTANCEOF OPERATOR");
        String text = "Hello";
        int number = 42;
        System.out.println("   \"Hello\" instanceof String: " + (text instanceof String));  // true


        // ===== 10. OPERATOR CHAINING =====
        System.out.println("\n10. OPERATOR CHAINING");
        int n1 = 5, n2 = 10, n3 = 15;
        boolean chainResult = (n1 < n2) && (n2 < n3) && (n1 < n3);
        System.out.println("   (5 < 10) && (10 < 15) && (5 < 15): " + chainResult);  // true

        String compoundLogic = (n1 > 0) && (n2 > 0) && (n3 > 0) ? "All positive" : "Not all positive";
        System.out.println("   Logic check: " + compoundLogic);  // All positive
    }
}

/*
 * EXPECTED OUTPUT:
 *
 * ===== JAVA OPERATORS DEMONSTRATION =====
 *
 * 1. ARITHMETIC OPERATORS
 *    a = 20, b = 10
 *    Addition (a + b): 30
 *    Subtraction (a - b): 10
 *    Multiplication (a * b): 200
 *    Division (a / b): 2
 *    Modulus (a % b): 0
 *    Integer Division (20 / 3): 6
 *    Float Division (20.0 / 3): 6.666666666666667
 *
 * 2. COMPARISON OPERATORS
 *    a = 20, b = 10
 *    a == b: false
 *    a != b: true
 *    a > b: true
 *    a < b: false
 *    a >= b: true
 *    a <= b: false
 *
 * 3. LOGICAL OPERATORS
 *    x = true, y = false
 *    x && y (AND): false
 *    x || y (OR): true
 *    !x (NOT): false
 *    !y (NOT): true
 *
 *    Truth Table for AND (&&):
 *    true && true = true
 *    true && false = false
 *    false && true = false
 *    false && false = false
 *
 *    Truth Table for OR (||):
 *    true || true = true
 *    true || false = true
 *    false || true = true
 *    false || false = false
 *
 * 4. BITWISE OPERATORS
 *    num1 = 5 (Binary: 0101)
 *    num2 = 3 (Binary: 0011)
 *    num1 & num2 (AND): 1
 *    num1 | num2 (OR): 7
 *    num1 ^ num2 (XOR): 6
 *    ~num1 (NOT): -6
 *    num1 << 1 (Left Shift): 10
 *    num1 >> 1 (Right Shift): 2
 *
 * 5. ASSIGNMENT OPERATORS
 *    Initial value: 10
 *    After += 5: 15
 *    After -= 3: 12
 *    After *= 2: 24
 *    After /= 4: 6
 *    After %= 4: 2
 *
 * 6. INCREMENT AND DECREMENT OPERATORS
 *    counter = 10
 *    counter++: 10
 *    counter after post-increment: 11
 *    ++counter: 12
 *    counter: 12
 *    counter--: 12
 *    counter after post-decrement: 11
 *    --counter: 10
 *    counter: 10
 *
 * 7. TERNARY OPERATOR (condition ? valueIfTrue : valueIfFalse)
 *    Age: 20
 *    Status: Adult
 *    Marks: 75
 *    Result: Pass
 *    Grade: B
 *
 * 8. OPERATOR PRECEDENCE
 *    10 + 5 * 2 = 20
 *    (10 + 5) * 2 = 30
 *
 * 9. INSTANCEOF OPERATOR
 *    "Hello" instanceof String: true
 *    42 instanceof Integer: false
 *
 * 10. OPERATOR CHAINING
 *     (5 < 10) && (10 < 15) && (5 < 15): true
 *     Logic check: All positive
 */

