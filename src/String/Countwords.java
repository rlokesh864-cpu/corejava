package String;

import java.util.Scanner;

public class Countwords {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a sentence: ");
        String input = scanner.nextLine();
        String[] words = input.trim().split("\\s+");
        System.out.println("Output: " + words.length);
        scanner.close();
    }
}
