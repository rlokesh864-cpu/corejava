package Polymorphism;

import java.util.Scanner;

public class EmployeeDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Employee emp;

        System.out.println("Enter Employee type(developer/manager): ");
        String type = scanner.nextLine();

        if (type.equalsIgnoreCase("developer")) {
            emp = new Developer();
        }
        else if (type.equalsIgnoreCase("manager")) {
            emp = new Manager();
        }
        else {
            emp = new Employee();
        }
        emp.calculatesalary();
        scanner.close();
    }
}
