package Polymorphism;

import java.util.Scanner;

public class VehicleDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Vehicle v;
        System.out.println("Enter vehicle type(car/bike): ");
        String type = scanner.nextLine();

        if (type.equalsIgnoreCase("Car")) {
            v = new Car();
        }
        else {
            v = new Bike();
        }
        v.start();
        System.out.println("Enter fuel Type: ");
        String fuel = scanner.nextLine();
        System.out.println("Enter tank capacity: ");
        int cap = scanner.nextInt();
        v.fuel(fuel);
        v.fuel(fuel, cap);
        scanner.close();
    }
}
