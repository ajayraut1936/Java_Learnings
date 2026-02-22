package org.example.Java_Self_Learning.Phase2.oops_concepts;

// Definition: A class is a blueprint for creating objects. It defines the properties (attributes) and behaviors (methods) that an object of that class will have.
// In simple words: A class is like a recipe for creating something. For example, a recipe for a cake is a class, and the actual cakes you bake are the objects.

// Example:
class Car {
    // Properties (attributes) of a car
    String color;
    String model;
    int year;

    // Behavior (method) of a car
    public void drive() {
        System.out.println("The " + color + " " + model + " is driving.");
    }
}

// Definition: An object is an instance of a class. It is a real-world entity that has properties and behaviors defined by its class.
// In simple words: An object is the actual thing you create based on the recipe (class).

public class ClassesAndObjects {
    public static void main(String[] args) {
        // Creating an object of the Car class
        Car myCar = new Car();

        // Setting the properties of the object
        myCar.color = "Red";
        myCar.model = "Tesla Model S";
        myCar.year = 2023;

        // Calling the method of the object
        myCar.drive();

        // Creating another object of the Car class
        Car anotherCar = new Car();
        anotherCar.color = "Blue";
        anotherCar.model = "Ford Mustang";
        anotherCar.year = 2022;
        anotherCar.drive();
    }
}
