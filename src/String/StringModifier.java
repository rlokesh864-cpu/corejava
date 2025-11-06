package String;

import java.util.Scanner;

public class StringModifier {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a sentence: ");
        String input = scanner.nextLine();
        String output = modifyString(input);
        System.out.println("Modified String: " + output);
        scanner.close();
    }
    public static String
    modifyString(String str) {
        String[] words = str.split( "\\s+");
        StringBuilder result = new StringBuilder(); 

        for(int i = 0; i < words.length; i++){
            String word = words[i];
            if ((i + 1) % 2 !=0) {
                result.append(word.toUpperCase());
            }
            else{
                result.append(new StringBuilder(word).reverse().toString());
            }
            if (i < words.length - 1) {
                result.append("   ");
            }
        }
        return result.toString();
    }
}
