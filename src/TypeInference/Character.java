package TypeInference;

import java.util.Scanner;

public class Character {
    public static void main(String[] args) {
        Scanner scanner  = new Scanner(System.in);
        System.out.println("Enter a character: ");
        var ch = scanner.next().charAt(3);

        System.out.println("You entered: " + ch);
        scanner.close();
    }
}
