package Arrays;
import java.util.Scanner;

public class Sumof2Darray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter number of rows" );
        int rows = scanner.nextInt();
        System.out.println("Enter number of coloumns: ");
        int cols = scanner.nextInt();
        int[][] array = new int[rows] [cols];
        int sum = 0;
        System.out.println("Enter the elements of the array: ");
        for(int i = 0; i < rows; i++){
            for(int j = 0; j < cols; j++){
                array[i][j] = scanner.nextInt();
                sum += array[i][j];
            }
        }
        System.out.println("Sum of elements: " +sum);
        scanner.close();

    }
}
