package Inheritance;

import java.util.Scanner;

public class Student extends Person {
    int rollNo;
    void input(String name, int rollNo){
        super.input(name);
        this.rollNo = rollNo;
    }
    void display(){
        super.display();
        System.out.println("Roll No: " + rollNo);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Student s =new Student();
        System.out.println("Enter name: ");
        String name  = scanner.nextLine();

        System.out.println("Enter roll number: ");
        int roll = scanner.nextInt();

        s.input(name, roll);
        s.display();
        scanner.close();
    }
}
