package String;
 
import java.util.Scanner;

public class CounntCharOccurances {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a sentence: ");
        String input = scanner.nextLine();
        System.out.println("Enter the character to count: ");
        char targetChar = scanner.next().charAt(0);

        var count = 0;
        for(int i = 0; i < input.length(); i++){
            if (input.charAt(i) == targetChar) {
                count++;
            }
        }
        System.out.println("Output: " +count);
        scanner.close();
    }
}
