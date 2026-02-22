package org.example.Java_Self_Learning.Phase2.oops_concepts;

// Definition: Polymorphism means "many forms". It allows objects to be treated as instances of their parent class rather than their actual class. It also allows methods to do different things based on the object it is acting upon.
// In simple words: Polymorphism is like a person who can play different roles. A man can be a father, a husband, and an employee at the same time. Similarly, a method can behave differently depending on the object.

// Example:
class Shape {
    public void draw() {
        System.out.println("Drawing a shape");
    }
}

class Circle extends Shape {
    @Override
    public void draw() {
        System.out.println("Drawing a Circle");
    }
}

class Rectangle extends Shape {
    @Override
    public void draw() {
        System.out.println("Drawing a Rectangle");
    }
}

class Triangle extends Shape {
    @Override
    public void draw() {
        System.out.println("Drawing a Triangle");
    }
}

public class PolymorphismConcept {
    public static void main(String[] args) {
        // Polymorphism in action:
        // We can use the parent class reference (Shape) to hold child class objects (Circle, Rectangle, Triangle)
        Shape myShape;

        myShape = new Circle();
        myShape.draw(); // Output: Drawing a Circle

        myShape = new Rectangle();
        myShape.draw(); // Output: Drawing a Rectangle

        myShape = new Triangle();
        myShape.draw(); // Output: Drawing a Triangle
    }
}
