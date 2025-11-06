package Polymorphism;

import java.util.Scanner;

public class RunTimeDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Animal animal;

        System.out.println("Enter animal type (dog/cat): ");
        String type = scanner.nextLine();

        if (type.equalsIgnoreCase("dog")) {
            animal = new Dog();
        } else if (type.equalsIgnoreCase("cat")) {
            animal = new Cat();
        } else {
            animal = new Animal();
        }
        animal.sound();
        scanner.close();
    }
}
