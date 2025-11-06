package AccessModifiers;

import java.util.Scanner;

public class SamePackageTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ProtectedExample obj = new ProtectedExample();
        System.out.print("Enter a number: ");
        int value = scanner.nextInt();
        obj.input(value);
        obj.display();
        scanner.close();
    }
}
