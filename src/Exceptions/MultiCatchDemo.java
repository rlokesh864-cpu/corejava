package Exceptions;

import java.util.Scanner;

public class MultiCatchDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try{
            System.out.println("Enter a number: ");
            int num =  scanner.nextInt();
            int[] arr = {10, 20, 30};
            System.out.println("Result: " + (100 / num));
            System.out.println("Array value: " + arr[num]);
        }
        catch(ArithmeticException e) {
            System.out.println("Cannot divide by zero!");
        }
        catch(ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index out of range!");
        }
        catch(Exception e) {
            System.out.println("Some error occured: " + e);
        }
        scanner.close();
    }
}
