package Polymorphism;

class Vehicle {
    void start() {
        System.out.println("Vehicle is starting...");
    }
    void fuel(String fuelType) {
        System.out.println("Vehicle runs on " + fuelType);
    }
    void fuel(String fuelType, int capacity) {
        System.out.println("Vehicle runs on " + fuelType + "with tank capacity " + capacity + "liters ");
    }
}
