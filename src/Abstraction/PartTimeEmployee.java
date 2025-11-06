package Abstraction;

class PartTimeEmployee extends Employee{
    PartTimeEmployee(String name, double baseSalary){
        super(name, baseSalary);
    }
    void calculateSalary() {
        System.out.println(name + "(Part Time) Salary: " + (baseSalary/2));
    }
}
