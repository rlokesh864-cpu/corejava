package List;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FirstNonRepeatingCharacter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Character> charList = new ArrayList<>();
        System.out.println("Enter number of characters in the list: ");
        int n = sc.nextInt();
        System.out.println("Enter " + n + " characters:");
        for(int i= 0; i < n; i++) {
            charList.add(sc.next().charAt(0));
        }
        Character firstNonRepeating = null;
        for(int i = 0; i < charList.size(); i++) {
            char current = charList.get(i);
            if (charList.indexOf(current) == charList.lastIndexOf(current)) {
                firstNonRepeating = current;
                break;
            }
        }
        if(firstNonRepeating != null) {
            System.out.println("First Non-Repeating Character: " + firstNonRepeating);
        }
        else {
            System.out.println("No non-repeating character found.");
        }
        sc.close();
    }
}
