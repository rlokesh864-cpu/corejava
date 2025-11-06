package Interfaces;

import java.util.Scanner;

public class MultipleInheriatnceDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Student s = new Student();
        System.out.println("Enter Name: ");
        String name = scanner.nextLine();
        System.out.println("Enter Age: ");
        int age = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Enter Course: ");
        String course = scanner.nextLine();
        System.out.println("Enter Marks: ");
        double marks = scanner.nextDouble();

        s.inputDetails(name, age);
        s.inputStudent(course, marks);

        System.out.println("\n--- Student Information---");
        s.displayDetails();
        s.displayStudent();

        scanner.close();
    }
}
