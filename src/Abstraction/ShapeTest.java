package Abstraction;

import java.util.Scanner;

public class ShapeTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Choose Shape (circle/rectangle): ");
        String shapeType = scanner.nextLine();

        Shape s;
        if (shapeType.equalsIgnoreCase("circle")) {
            System.out.println("Enter radius: ");
            double r = scanner.nextDouble();
            s =  new Circle(r);
        } else {
            System.out.println("Enter length: ");
            double l = scanner.nextDouble();
            System.out.println("Enter width: ");
            double w = scanner.nextDouble();
            s = new Rectangle(l, w);
        }
        System.out.println("Area: " + s.arae());
        scanner.close();
    }
}
