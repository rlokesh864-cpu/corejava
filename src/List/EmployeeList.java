package List;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Employee {
    String name;
    int id;
    double salary;
    String country;

    Employee(String name, int id, double salary, String country) {
        this.name = name;
        this.id = id;
        this.salary = salary;
        this.country = country;
    }
    @Override 
    public String toString() {
        return "Employee [ID=" + id + ", Name =" + name + ", Salary =" + salary + ", Country =" + country + "]"; 
    }
}
public class EmployeeList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Employee> employees = new ArrayList<>();
        System.out.println("Enter number of employees: ");
        int n =sc.nextInt();
        sc.nextLine();
        for(int i = 0; i < n; i++) {
            System.out.println("\nEnter dedtails for Employee " + (i + 1));
            System.out.println("Enter Name: ");
            String name = sc.nextLine();
            System.out.println("Enter ID: ");
            int id = sc.nextInt();
            System.out.println("Enter Salary: ");
            double salary = sc.nextDouble();
            sc.nextLine();
            System.out.println("Enter Country: ");
            String country = sc.nextLine();

            employees.add(new Employee(name, id, salary, country));
        }
        System.out.println("\nEmployee List:");
        for(Employee emp : employees) {
            System.out.println(emp);
        }
        sc.close();
    }
}
