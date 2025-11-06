package String;

import java.util.Scanner;

public class CountCharacter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.err.println("Enter a string: ");
        String input = scanner.nextLine();

        int count = 0;
        for(int i = 0; i < input.length(); i++){
            if (input.charAt(i) != ' ') {
                count++;
                
            }
        }
        System.out.println("Output:" +count);
        scanner.close();
    }

}