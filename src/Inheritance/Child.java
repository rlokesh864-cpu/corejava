package Inheritance;

import java.util.Scanner;

public class Child extends Parent {
    void sayHey(){
        System.out.println("Hey from Child");
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Child obj = new Child();

        obj.sayHello();
        obj.sayHi();
        obj.sayHey();
        scanner.close();
    }
}
