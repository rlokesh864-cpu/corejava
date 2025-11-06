package Arrays;
import java.util.Scanner;

public class Minlengthword {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter number of words: ");
        int n = scanner.nextInt();
        scanner.nextLine();
        String[] words = new String[n];
        System.out.println(" Enter " + n + " words: ");
        for (int i = 0; i < n; i++){
            words[i] = scanner.nextLine();
        }
        String minword = words[0];
        int index = 0;
        for(int i = 0; i < n; i++){
            if(words[i].length() < minword.length()){
                minword = words[i];
                index = i;
            }
        }
        System.out.println(" Value - " + minword);
        System.out.println( "Index -" + index);
        scanner.close();
    }
    
}
