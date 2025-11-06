package Arrays;
import java.util.Scanner;

public class SqurareMatrix {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter number of rows:");
        int rows = scanner.nextInt();
        System.out.println("Enter number of columns");
        int cols = scanner.nextInt();
        int[][] matrix =  new int[rows][cols];
        int[][] squrareMatrix = new int[rows][cols];

        System.out.println("Enter elements of  the matrix: ");
        for(int i = 0; i  < rows; i++){
            for(int  j = 0;j < cols; j++){
                matrix[i][j] = scanner.nextInt();
                squrareMatrix[i][j] = matrix[i][j] * matrix[i][j];          
            }
        }
        System.out.println("\nOriginal Matrix: ");
        for(int i = 0; i < rows; i++){
            for(int  j = 0; j< cols; j++){
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
        }
        System.out.println("\nSquared Matrix: ");
        for(int i = 0; i < rows; i++){
            for(int  j = 0; j< cols; j++){
                System.out.print(squrareMatrix[i][j] + "\t");
            }
            System.out.println();
            scanner.close();
        }

    }
}
