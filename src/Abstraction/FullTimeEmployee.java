package Abstraction;

class FullTimeEmployee extends Employee{
    FullTimeEmployee(String name, double baseSalary){
        super(name, baseSalary);
    }
    void calculateSalary(){
        System.out.println(name + "(Full Time) Salary: " + (baseSalary + 5000));
    }
}
