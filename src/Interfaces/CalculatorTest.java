package Interfaces;

import java.util.Scanner;

public class CalculatorTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculator calculator = new SimpleCalculator();
        System.out.print("Enter first number: ");
        int x = scanner.nextInt();
        System.out.print("Enter second number: ");
        int y = scanner.nextInt();

        System.out.println("Addition: " + calculator.add(x, y));
        System.out.println("Subtraction: " + calculator.subtract(x, y));
        System.out.println("Multiplication: " + calculator.multiply(x, y));
        System.out.println("Division: " + Calculator.divide(x, y));

        scanner.close();
    }
}
