package String;

import java.util.Scanner;

public class ReverseEachWord {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a sentence: ");
        String input = scanner.nextLine();
        String[] words = input.split("\s+");
        StringBuilder result = new StringBuilder();

        for(String word : words){
            StringBuilder reversedWord = new StringBuilder(word).reverse();
            result.append(reversedWord).append("    ");
        }
        System.out.println("Input: " + input);
        System.out.println("Output: " +result.toString().trim());
        scanner.close();
    }
}
