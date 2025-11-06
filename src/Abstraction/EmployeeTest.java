package Abstraction;

import java.util.Scanner;

public class EmployeeTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter Employee name: ");
        String name = scanner.nextLine();

        System.out.println("Enter Base Salary: ");
        double salary = scanner.nextDouble();
        scanner.nextLine();

        System.out.println("Enter Employee Type(full/part): ");
        String type = scanner.nextLine();

        Employee emp;
        if (type.equalsIgnoreCase("full")) {
            emp = new FullTimeEmployee(name, salary);
        } else {
            emp = new PartTimeEmployee(name, salary);
        }
        emp.calculateSalary();
        scanner.close();
    }
}
