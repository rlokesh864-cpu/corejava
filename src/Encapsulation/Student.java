package Encapsulation;

import java.util.Scanner;

public class Student {
    private String name;
    private int age;

    public void setName(String name){
        this.name = name;
    }
    public void setAge(int age){
        this.age = age;
    }
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Student student = new Student();

        System.out.println("Enter student name: ");
        String name = scanner.nextLine();
        student.setName(name);

        System.out.println("Enter student age: ");
        int age = scanner.nextInt();
        student.setAge(age);

        System.out.println("Student Name: " + student.getName());
        System.out.println("Student Age: " + student.getAge());
        scanner.close();
    }
}
