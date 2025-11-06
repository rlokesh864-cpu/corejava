package Inheritance;

import java.util.Scanner;

public class Dog extends Animal {
    void bark() {
        System.out.println(name + " is barking! ");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Dog dog = new Dog();

        System.out.println("Enter dog name: ");
        String dogName = scanner.nextLine();

        dog.inputName(dogName);  
        dog.display();           
        dog.bark();              

        scanner.close();
    }
}
