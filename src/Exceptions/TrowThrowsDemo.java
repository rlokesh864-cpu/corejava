package Exceptions;

import java.util.Scanner;

public class TrowThrowsDemo {
    public static void checkAge(int age)
    throws Exception {
        if (age < 18) {
            throw new Exception("Age must be 18 or above to vote");
        } else {
            System.out.println("Tou are eligible to vote. ");
        }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try{
            System.out.println("Enter age: ");
            int age = scanner.nextInt();
            checkAge(age);
        }
        catch(Exception e) {
            System.out.println("Exception: " + e.getMessage());
        }
        scanner.close();
    }
}
