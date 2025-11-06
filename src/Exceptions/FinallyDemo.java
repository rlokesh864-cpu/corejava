package Exceptions;

import java.util.Scanner;

public class FinallyDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try{
            System.out.println("Enter a number: ");
            int num = scanner.nextInt();
            int result = 50 / num;
            System.out.println("Result: " + result);
        }
        catch (ArithmeticException e) {
            System.out.println("Error: Division by zero!");
        }
        finally{
            System.out.println("This block always executes(closing resources).");
            scanner.close();
        }
    }
}
