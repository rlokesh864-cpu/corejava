package TypeInference;

import java.util.Scanner;

public class Sumofnumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter first number: ");
        var a = scanner.nextInt();

        System.out.println("Enter second number: ");
        var b = scanner.nextInt();

        var sum = a + b ;
        System.out.println("Sum = " + sum);
        scanner.close();
    }
}
