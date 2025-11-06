package String;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class EvenwordsArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a sentence: ");
        String input = scanner.nextLine();
        String[] words = input.split(" ");
        List<String> evenPositionWords = new ArrayList<>();
        
        for(int i = 0; i < words.length; i++){
            if (i % 2 !=0) {
                evenPositionWords.add(words[i]);
            }
        }
        String[] result = evenPositionWords.toArray(new String [0]);

        System.out.println("Output: ");
        System.out.println(Arrays.toString(result));
        scanner.close();
    }
    
}
