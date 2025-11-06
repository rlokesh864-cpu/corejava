package Arrays;
import java.util.Scanner;

public class ReverseArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the number of elements");
        int n = scanner.nextInt();
        boolean[] array = new boolean[n];
        System.out.println("Enter" + n + "boolean values (true/false): ");
        for(int i = 0; i < n; i++){
            array[i] = scanner.nextBoolean();
        }
        int left = 0;
        int right = n - 1;
        while(left < right){
            boolean temp = array[left];
            array[left] = array[right];
            array[right] = temp;

            left++;
            right--;
        }
        System.out.println("Reversed array: [");
        for(int i = 0;i < n; i++){
            System.out.println(array[i]);
            if (i < n - 1) {
                System.out.println(" , ");
            }
        }
        System.out.println("]");
        scanner.close();
    }
}
