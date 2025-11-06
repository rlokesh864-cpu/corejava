package Inheritance;

import java.util.Scanner;

public class Developer extends Employee{
    String tech;

    Developer(String name, String tech){
        super(name);
        this.tech = tech;
    }
    void show(){
        System.out.println("Name: " + empName);
        System.out.println("Technology: " + tech);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter employee name: ");
        String name = scanner.nextLine();
        System.out.println("Enter technology: ");
        String tech = scanner.nextLine();

        Developer dev = new Developer(name, tech);
        dev.show();
        scanner.close();
    }
}
