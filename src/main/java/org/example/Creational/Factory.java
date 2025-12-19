package org.example.Creational;

/**
 * Factory Design Pattern Example
 * This pattern provides an interface for creating objects without specifying
 * their exact classes.
 */

// Product interface
interface Vehicle {
    void start();
}

// Concrete Product 1
class Car implements Vehicle {
    @Override
    public void start() {
        System.out.println("Car started");
    }
}

// Concrete Product 2
class Bike implements Vehicle {
    @Override
    public void start() {
        System.out.println("Bike started");
    }
}

// Factory class
public class Factory {

    // Factory method to create Vehicle instances
    public static Vehicle getInstance(String type) {
        return switch (type.toLowerCase()) {
            case "car" -> new Car();
            case "bike" -> new Bike();
            default -> throw new IllegalArgumentException("Vehicle type not found: " + type);
        };
    }

    // Demonstration
    public static void main(String[] args) {
        // Create different vehicles using the factory
        Vehicle car = Factory.getInstance("car");
        car.start();

        Vehicle bike = Factory.getInstance("bike");
        bike.start();

        // Demonstrate error handling
        try {
            Vehicle unknown = Factory.getInstance("truck");
            unknown.start();
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
