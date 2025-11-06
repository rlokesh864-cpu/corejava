package Polymorphism;

import java.util.Scanner;

public class CompileTimeDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculator calculator = new Calculator();

        System.out.print("Enter two integers: ");
        int x = scanner.nextInt();
        int y = scanner.nextInt();

        System.out.print("Enter three integers: ");
        int p = scanner.nextInt();
        int q = scanner.nextInt();
        int r = scanner.nextInt();

        System.out.println("Enter two douoble values: ");
        double d1 = scanner.nextDouble();
        double d2 =  scanner.nextDouble();

        System.out.println("Sum of two integers: " + calculator.add(x, y));
        System.out.println("Sum of three integers: " + calculator.add(p, q, r));
        System.out.println("Sum of two doubles: " + calculator.add(d1, d2));

        scanner.close();
    }
}
