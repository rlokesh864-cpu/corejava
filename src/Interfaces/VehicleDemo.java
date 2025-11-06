package Interfaces;

import java.util.Scanner;

public class VehicleDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Choose Vehicle(1. Car, 2. Bike): ");
        int choice = scanner.nextInt();
        Vehicle v;
        if (choice == 1) {
            v = new Car();
        } else {
            v = new Bike();
        }
        v.start();
        v.stop();

        scanner.close();
    }
}
