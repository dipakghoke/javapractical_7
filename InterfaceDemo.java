/*
 * Program demonstrating Interfaces in Java
 */

// Interface
interface Vehicle {
    void start(); // abstract method
}

// Implementing Class 1
class Car implements Vehicle {
    @Override
    public void start() {
        System.out.println("Car starts with a key.");
    }
}

// Implementing Class 2
class Bike implements Vehicle {
    @Override
    public void start() {
        System.out.println("Bike starts with self start button.");
    }
}

public class InterfaceDemo {
    public static void main(String args[]) {
        // Polymorphism via Interface Reference
        Vehicle v1 = new Car();
        Vehicle v2 = new Bike();

        v1.start();
        v2.start();
    }
}