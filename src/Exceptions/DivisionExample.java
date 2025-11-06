package Exceptions;

import java.util.Scanner;

public class DivisionExample {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.println("Enter numerator: ");
            int num = scanner.nextInt();
            System.out.println("Enter denominator: ");
            int den = scanner.nextInt();

            int result = num / den;

            System.out.println("Result: " + result);
        }
        catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed!");
        }
        scanner.close();
    }
}
