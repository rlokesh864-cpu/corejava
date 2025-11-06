package AccessModifiers;

import java.util.Scanner;

public class TestPublic {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PublicExample obj = new PublicExample();
        System.out.println("Enter a number: ");
        int value = scanner.nextInt();
        obj.input(value);
        obj.display();
        scanner.close();
    }
}
