package Abstraction;

import java.util.Scanner;

public class AnimalTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Choose an animal(dog/cat): ");
        String choice = scanner.nextLine();

        Animal a;
        if (choice.equalsIgnoreCase("dog")) {
            a = new Dog();
        } else {
            a = new Cat();
        }
        a.sound();
        a.sleep();
        scanner.close();
    }
}
