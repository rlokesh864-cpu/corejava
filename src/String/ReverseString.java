package String;

import java.util.Scanner;

public class ReverseString {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String input = scanner.nextLine();

        StringBuilder reversedString = new StringBuilder(input).reverse();

        System.out.println("Input: " + input);
        System.out.println("Output: " + reversedString.toString());
        scanner.close();
    }
}
