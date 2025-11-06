package Arrays;
import java.util.Scanner;

public class MaxValueIndex {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the number of elements: ");
        int n = scanner.nextInt();
        int[]array = new int[n];
        System.out.println(" Enter " + n + " elements ");
        for(int i = 0; i < n; i++){
            array[i] = scanner.nextInt();
        }
        int max = array[0];
        int index = 0;
        for(int i = 0; i < n; i++){
            if (array[i] > max) {
                max = array[i];
                index = i;
            }
        }
        System.out.println("Value - " + max);
        System.out.println("Index - " + index);
        scanner.close();
    }
}
