package List;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.stream.Collectors;

class Employee {
    String name;
    int id;
    double salary;
    String country;

    Employee(String name, int id, double salary, String country){
        this.name = name;
        this.id = id;
        this.salary = salary;
        this.country = country;
    }
}
public class GroupEmployeesbyCountry {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of employees: ");
        int n = sc.nextInt();
        sc.nextLine();
        List<Employee> employees = new ArrayList<>();
        for(int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Employee " + (i + 1) + " : ");
            System.out.println("Name: ");
            String name = sc.nextLine();
            System.out.println("ID: ");
            int id = sc.nextInt();

            System.out.println("Salary: ");
            double salary = sc.nextDouble();
            sc.nextLine();

            System.out.println("Country: ");
            String country = sc.nextLine();

            employees.add(new Employee(name, id, salary, country));
        }
        Map<String, List<Employee>> groupedByCountry = employees.stream().collect(Collectors.groupingBy(e -> e.country, TreeMap::new, Collectors.toList()));

        System.out.println("\n---Employees Grouped by Country ---");
        for(Map.Entry<String, List<Employee>> entry : groupedByCountry.entrySet()) {
            System.out.println(entry.getKey());
            for(Employee emp : entry.getValue()) {
                System.out.println(emp.name);
            }
            System.out.println();
        }
        sc.close();
    }
}
