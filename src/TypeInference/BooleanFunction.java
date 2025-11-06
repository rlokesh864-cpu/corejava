package TypeInference;

import java.util.Scanner;

public class BooleanFunction {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your age: ");
        var age = scanner.nextInt();
        var isAdult = age >= 18;
        System.out.println("Are you an adult?" + isAdult);
        scanner.close();
    }

}
