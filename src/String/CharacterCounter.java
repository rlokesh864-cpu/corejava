package String;

import java.util.Scanner;

public class CharacterCounter {
    public static void
    countCharacters(String input){
        int UppercaseCount = 0;
        int lowercaseCount = 0;
        int digitCount = 0;
        int specialCharCount = 0;

        for(char ch : input.toCharArray()){
            if (Character.isUpperCase(ch)) {
                UppercaseCount++;
            }
            else if (Character.isLowerCase(ch)) {
                lowercaseCount++;
            }
            else if (Character.isDigit(ch)) {
                digitCount++;
            }
            else {
                specialCharCount++;
            }
        }
        System.out.println("Input: " + input);
        System.out.println("Uppercase letters - " + UppercaseCount);
        System.out.println("Lowercase letters - " + lowercaseCount);
        System.out.println("Special letters - " + specialCharCount);
        System.out.println("Digit - " + digitCount);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String input = scanner.nextLine();
        countCharacters(input);
        scanner.close();
    }
}

