package org.example.Java_Self_Learning.Phase2.oops_concepts;

// Definition: Inheritance is a mechanism in which one object acquires all the properties and behaviors of a parent object. It's a way to create a new class from an existing class.
// In simple words: Inheritance is like a child inheriting traits from its parents. The child (subclass) gets all the features of the parent (superclass) and can also have its own unique features.

// Example:
// Parent class (also called Superclass or Base class)
class Animal {
    String name;

    public Animal(String name) {
        this.name = name;
    }

    public void eat() {
        System.out.println(name + " is eating.");
    }

    public void sleep() {
        System.out.println(name + " is sleeping.");
    }
}

// Child class (also called Subclass or Derived class) inheriting from Animal
class Dog extends Animal {
    String breed;

    public Dog(String name, String breed) {
        // Call the constructor of the parent class
        super(name);
        this.breed = breed;
    }

    // Dog has its own unique behavior
    public void bark() {
        System.out.println(name + " the " + breed + " is barking.");
    }
}

// Another Child class inheriting from Animal
class Cat extends Animal {
    public Cat(String name) {
        super(name);
    }

    // Cat has its own unique behavior
    public void meow() {
        System.out.println(name + " the Cat is meowing.");
    }
}

public class InheritanceConcept {
    public static void main(String[] args) {
        // Create an object of the Dog class
        Dog myDog = new Dog("Buddy", "Golden Retriever");
        myDog.eat();   // Inherited from Animal
        myDog.sleep(); // Inherited from Animal
        myDog.bark();  // Specific to Dog

        System.out.println();

        // Create an object of the Cat class
        Cat myCat = new Cat("Whiskers");
        myCat.eat();   // Inherited from Animal
        myCat.sleep(); // Inherited from Animal
        myCat.meow();  // Specific to Cat
    }
}
