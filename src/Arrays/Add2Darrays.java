package Arrays;
import java.util.Scanner;

public class Add2Darrays {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int rows = 3;
        int cols = 3;

        int[][] array1 = new int[rows][cols];
        int[][] array2 = new int[rows][cols];
        int[][] sumArray = new int[rows][cols];
        System.out.println("Enetr elements of first array(3*3): ");
        for(int i = 0; i < rows; i++){
            String line = scanner.nextLine();
            for(int j = 0 ; j < cols; j++){
                array1[i][j] = Character.getNumericValue(line.charAt(j));
            }
        }
         System.out.println("Enetr elements of second array(3*3): ");
        for(int i = 0; i < rows; i++){
            String line = scanner.nextLine();
            for(int j = 0 ; j < cols; j++){
                array2[i][j] = Character.getNumericValue(line.charAt(j));
            }
        }
        System.out.println("Output: ");
        for(int i = 0; i < rows; i++){
            for(int j = 0; j < cols; j++){
                sumArray[i][j] = array1[i][j] + array2[i][j];
                System.out.print(sumArray[i][j]);
            }
            System.out.println();
            scanner.close();
        }
    }
}
