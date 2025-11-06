package TypeInference;

import java.util.Scanner;

public class AreaOfCircle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter radius of circle: ");
        var radius = scanner.nextDouble();
        var area = Math.PI * radius * radius;

        System.out.println("Area of circle: " + area);
        scanner.close();
    }
}
