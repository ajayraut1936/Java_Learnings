package org.example.Java_Self_Learning.Phase2.oops_concepts;

// Definition: Abstraction is the process of hiding the implementation details and showing only the functionality to the user. It focuses on what the object does instead of how it does it.
// In simple words: Abstraction is like driving a car. You know how to use the steering wheel, accelerator, and brakes, but you don't need to know how the engine works internally.

// Example:
// Abstract class (cannot be instantiated directly)
abstract class Vehicle {
    // Abstract method (does not have a body)
    public abstract void startEngine();

    // Concrete method (has a body)
    public void stopEngine() {
        System.out.println("Engine stopped.");
    }
}

// Concrete class implementing the abstract method
class Motorcycle extends Vehicle {
    @Override
    public void startEngine() {
        System.out.println("Motorcycle engine started with a kick.");
    }
}

// Another concrete class implementing the abstract method
class Truck extends Vehicle {
    @Override
    public void startEngine() {
        System.out.println("Truck engine started with a key.");
    }
}

public class AbstractionConcept {
    public static void main(String[] args) {
        // We cannot create an object of the abstract class Vehicle directly
        // Vehicle myVehicle = new Vehicle(); // This would cause an error

        // But we can use the abstract class as a reference
        Vehicle myBike = new Motorcycle();
        myBike.startEngine(); // Output: Motorcycle engine started with a kick.
        myBike.stopEngine();  // Output: Engine stopped.

        System.out.println();

        Vehicle myTruck = new Truck();
        myTruck.startEngine(); // Output: Truck engine started with a key.
        myTruck.stopEngine();  // Output: Engine stopped.
    }
}
