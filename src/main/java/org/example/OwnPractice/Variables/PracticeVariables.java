package org.example.OwnPractice.Variables;

public class PracticeVariables {

    // Instance variables (non-static)
    String name = "Ajay";
    int age = 25;

    // Static variable (shared across all instances)
    static String country = "India";
    static int population = 1400000000;

    // Final variable (constant)
    final String language = "Java";
    final int year = 2024;

    // Static final variable (constant for the class)
    static final String PLANET = "Earth";
    static final double GRAVITY = 9.81;

    // Mehtod to demonstrate local variables
    public void demonstrateLocalVariables() {
        // Local variables (declared inside a method)
        int localVar1 = 100;
        String localVar2 = "Hello, World!";
        System.out.println("Local Variable 1: " + localVar1);
        System.out.println("Local Variable 2: " + localVar2);
    }

    public static void main(String[] args){

        // Print local variable demonstration
        PracticeVariables Localvariables = new PracticeVariables();
        Localvariables.demonstrateLocalVariables(); // This will print the local variables declared in the demonstrateLocalVariables method.

        // how to access local variables outside the method? - we cannot access local variables outside the method as they are only accessible within the method they are declared in.
        // is there any way to access local variables outside the method? - No, local variables are not accessible outside the method they are declared in. They are created when the method is called and destroyed when the method finishes execution.
        // getter and setter methods are used to access instance variables outside the class, but they cannot be used to access local variables outside the method.


        // Print instance variables
        System.out.println("Instance Variable - Name: " + Localvariables.name);
        System.out.println("Instance Variable - Age: " + Localvariables.age);

        // Print static variables
        System.out.println("Static Variable - Country: " + PracticeVariables.country);
        System.out.println("Static Variable - Population: " + PracticeVariables.population);

        // Print final variables
        System.out.println("Final Variable - Language: " + Localvariables.language);
        System.out.println("Final Variable - Year: " + Localvariables.year);

        // Print static final variables
        System.out.println("Static Final Variable - Planet: " + PracticeVariables.PLANET);
        System.out.println("Static Final Variable - Gravity: " + PracticeVariables.GRAVITY);



    }


}
