package org.example.Java_Self_Learning.Phase1;

/**
 * VariablesDemo - Understanding Java Variables
 *
 * Variables are containers for storing data values.
 * -------------------------------------------------------------------------------------------------------------
 * Types of variables in Java:
 * -------------------------------------------------------------------------------------------------------------
 * 1. Local Variables - declared inside methods, blocks, or constructors
 // meaning they are only accessible within the method, block, or constructor where they are declared

 * 2. Instance Variables - declared in a class, but not static
 // meaning they belong to individual objects created from the class

 * 3. Static Variables - declared with the 'static' keyword
 // meaning they belong to the class itself and are shared by all instances

 * 4. Final Variables - constant values (cannot be changed once assigned)
 // meaning once a final variable is assigned a value, it cannot be modified

 * 5. Final Static Variables - constant values for the entire class
 // meaning a final static variable is a constant that belongs to the class and cannot be changed

* -------------------------------------------------------------------------------------------------------------
 * Aspect            || Instance Variable                  || Static Variable
 * ------------------||------------------------------------||------------------------------------
 * Definition        || Belongs to an object               || Belongs to the class
 * Memory Allocation || Each object gets its own copy      || Only one copy shared across all objects
 * Access            || Accessed via object reference      || Accessed via class name or object reference
 * Lifetime          || Exists as long as the object lives || Exists until program ends (class unloaded)
 * Use Case          || Stores data unique to each object  || Stores data common to all objects
 * Example           || String name;                       || static int population;
 */


public class VariablesDemo {
    // ===== CLASS LEVEL (STATIC) VARIABLES =====
    // Static variables are shared across all instances of the class // [ meaning they belong to the class, not individual objects ]
    static int staticVariable = 100;
    static final String CONSTANT = "I am a constant";  // Final static = constant

    // ===== INSTANCE VARIABLES =====
    // Instance variables have different values for each object // [ meaning each object created from the class has its own copy of these variables ]
    int instanceVariable = 50;
    String name = "Java Learner";
    boolean isActive = true;

    public static void main(String[] args) {
        System.out.println("===== VARIABLE TYPES IN JAVA =====\n");

        // ===== 1. LOCAL VARIABLES ===== // [ meaning variables that are declared inside methods, blocks, or constructors and are only accessible within that scope ]
        System.out.println("1. LOCAL VARIABLES");
        System.out.println("   (declared inside methods, blocks - only accessible within that scope)");
        int localVar1 = 10;
        String localVar2 = "Hello";
        double localVar3 = 3.14;
        {
            // Block scope local variable // [ meaning a variable that is declared inside a block (like an if statement or loop) and is only accessible within that block ]
            int blockScopeVar = 999;
            System.out.println("   Block scope variable: " + blockScopeVar);
        }
        // blockScopeVar is not accessible here
        System.out.println("   Local variables: " + localVar1 + ", " + localVar2 + ", " + localVar3);

        // ===== 2. INSTANCE VARIABLES =====
        System.out.println("\n2. INSTANCE VARIABLES");
        System.out.println("   (declared in class, each object has its own copy)");
        VariablesDemo obj1 = new VariablesDemo();
        VariablesDemo obj2 = new VariablesDemo();
        obj1.instanceVariable = 100;
        obj2.instanceVariable = 200;
        System.out.println("   Object 1 instance variable: " + obj1.instanceVariable);
        System.out.println("   Object 2 instance variable: " + obj2.instanceVariable);
        System.out.println("   Name: " + obj1.name);
        System.out.println("   Is Active: " + obj1.isActive);

        // ===== 3. STATIC VARIABLES =====
        System.out.println("\n3. STATIC VARIABLES");
        System.out.println("   (shared across all instances of the class)");
        System.out.println("   Initial static variable: " + VariablesDemo.staticVariable);
        VariablesDemo.staticVariable = 500;
        System.out.println("   After modification: " + VariablesDemo.staticVariable);
        System.out.println("   Accessed via obj1: " + obj1.staticVariable);  // Same value
        System.out.println("   Accessed via obj2: " + obj2.staticVariable);  // Same value

        // ===== 4. FINAL VARIABLES (Constants) =====
        System.out.println("\n4. FINAL VARIABLES (CONSTANTS)");
        System.out.println("   (cannot be modified after initialization)");
        System.out.println("   Constant value: " + VariablesDemo.CONSTANT);
        final int MAX_USERS = 100;  // Local final variable
        final String API_KEY = "ABC123XYZ";
        System.out.println("   Max users: " + MAX_USERS);
        System.out.println("   API key: " + API_KEY);
        // MAX_USERS = 200;  // ERROR: Cannot reassign final variable

        // ===== 5. VARIABLE NAMING CONVENTIONS =====
        System.out.println("\n5. VARIABLE NAMING CONVENTIONS");
        System.out.println("   Java naming rules:");
        String camelCaseVar = "camelCase";  // Variables and methods
        String PascalCaseClass = "PascalCase";  // Classes
        String CONSTANT_CASE = "CONSTANT_CASE";  // Constants
        System.out.println("   camelCase for variables: " + camelCaseVar);
        System.out.println("   PascalCase for classes");
        System.out.println("   CONSTANT_CASE for constants: " + CONSTANT_CASE);

        // ===== 6. VARIABLE DECLARATION STYLES =====
        System.out.println("\n6. VARIABLE DECLARATION STYLES");
        int a = 10, b = 20, c = 30;  // Multiple variables same line
        System.out.println("   Multiple declaration: a=" + a + ", b=" + b + ", c=" + c);

        int x;
        x = 100;  // Declaration first, then initialization
        System.out.println("   Declared then initialized: " + x);

        // ===== 7. VARIABLE SCOPE DEMONSTRATION =====
        System.out.println("\n7. VARIABLE SCOPE DEMONSTRATION");
        demonstrateScope();

        // ===== 8. SHADOWING (LOCAL VARIABLE HIDING INSTANCE VARIABLE) =====
        System.out.println("\n8. VARIABLE SHADOWING");
        System.out.println("   Instance variable name: " + obj1.name);
        String name = "Local Variable";  // Shadows instance variable
        System.out.println("   Local variable name: " + name);
        System.out.println("   To access instance var: " + obj1.name);
    }

    /**
     * Method to demonstrate variable scope
     */
    static void demonstrateScope() {
        int methodVar = 1000;
        System.out.println("   Method scope variable: " + methodVar);

        if (true) {
            int ifVar = 2000;
            System.out.println("   If block variable: " + ifVar);
        }
        // ifVar not accessible here

        for (int i = 0; i < 1; i++) {
            int forVar = 3000;
            System.out.println("   For loop variable: " + forVar);
        }
        // forVar not accessible here
    }
}

/*
 * EXPECTED OUTPUT:
 *
 * ===== VARIABLE TYPES IN JAVA =====
 *
 * 1. LOCAL VARIABLES
 *    (declared inside methods, blocks - only accessible within that scope)
 *    Block scope variable: 999
 *    Local variables: 10, Hello, 3.14
 *
 * 2. INSTANCE VARIABLES
 *    (declared in class, each object has its own copy)
 *    Object 1 instance variable: 100
 *    Object 2 instance variable: 200
 *    Name: Java Learner
 *    Is Active: true
 *
 * 3. STATIC VARIABLES
 *    (shared across all instances of the class)
 *    Initial static variable: 100
 *    After modification: 500
 *    Accessed via obj1: 500
 *    Accessed via obj2: 500
 *
 * 4. FINAL VARIABLES (CONSTANTS)
 *    (cannot be modified after initialization)
 *    Constant value: I am a constant
 *    Max users: 100
 *    API key: ABC123XYZ
 *
 * 5. VARIABLE NAMING CONVENTIONS
 *    Java naming rules:
 *    camelCase for variables: camelCase
 *    PascalCase for classes
 *    CONSTANT_CASE for constants: CONSTANT_CASE
 *
 * 6. VARIABLE DECLARATION STYLES
 *    Multiple declaration: a=10, b=20, c=30
 *    Declared then initialized: 100
 *
 * 7. VARIABLE SCOPE DEMONSTRATION
 *    Method scope variable: 1000
 *    If block variable: 2000
 *    For loop variable: 3000
 *
 * 8. VARIABLE SHADOWING
 *    Instance variable name: Java Learner
 *    Local variable name: Local Variable
 *    To access instance var: Java Learner
 */

