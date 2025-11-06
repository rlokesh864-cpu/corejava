package Exceptions;

import java.util.Scanner;

public class CustomExceptionDemo {
    public static void checkMarks(int marks) throws InvalidMarksException {
        if (marks < 0 || marks > 100) {
            throw new
            InvalidMarksException("Marks should be between 0 and 100!");
        }
        else {
            System.out.println("Valid Marks: " + marks);
        }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.println("Enter marks: ");
            int marks = scanner.nextInt();
            checkMarks(marks);
        }
        catch (InvalidMarksException e) {
            System.out.println("Error: " + e.getMessage());
        }
        scanner.close();
    }
}
