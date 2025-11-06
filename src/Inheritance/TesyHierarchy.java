package Inheritance;

import java.util.Scanner;

public class TesyHierarchy {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Choose vehicle(car/bike): ");
        String choice = scanner.nextLine();
        if (choice.equalsIgnoreCase("car")) {
            Car car = new Car();
            car.start();
            car.carFeature();            
        } else if (choice.equalsIgnoreCase("bike")) {
            Bike bike = new Bike();
            bike.start();
            bike.bikeFeature();
        }
        else{
            System.out.println("Invalid choice.");
        }
        scanner.close();
    }
}
