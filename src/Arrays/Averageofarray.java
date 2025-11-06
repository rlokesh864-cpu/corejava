package Arrays;
import java.util.Scanner;

public class Averageofarray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the number elements in the array: ");
        int n = scanner.nextInt();

        int[] numbers = new int [n];
        int sum = 0;
        System.out.println(" Enter " + n + " integers ");
        for(int i = 0; i < n; i++){
            numbers[i] = scanner.nextInt();
            sum += numbers[i]; 
        }
        double average = (double) sum / n;
        System.out.println("The sum of the array elements is: " +sum);
        System.out.println("the average of the array elemnts is:" +average);
        scanner.close();
    }
    
}
