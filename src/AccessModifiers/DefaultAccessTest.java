package AccessModifiers;

import java.util.Scanner;

public class DefaultAccessTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DefaultExample obj = new DefaultExample();
        System.out.println("Enter a number: ");
        int value = scanner.nextInt();
        obj.input(value);
        obj.show();
        scanner.close();
    }
}
