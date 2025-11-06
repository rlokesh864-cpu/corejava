package Arrays;
import java.util.Scanner;

public class CommonMatrixElements {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input dimensions
        System.out.print("Enter number of rows: ");
        int rows = scanner.nextInt();

        System.out.print("Enter number of columns: ");
        int cols = scanner.nextInt();

        int[][] matrix1 = new int[rows][cols];
        int[][] matrix2 = new int[rows][cols];

        // Input matrix1
        System.out.println("Enter elements of Matrix 1:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix1[i][j] = scanner.nextInt();
            }
        }

        // Input matrix2
        System.out.println("Enter elements of Matrix 2:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix2[i][j] = scanner.nextInt();
            }
        }

        // Print matrix1
        System.out.println("\nMatrix 1:");
        for (int[] row : matrix1) {
            for (int num : row) {
                System.out.print(num + "\t");
            }
            System.out.println();
        }

        // Print matrix2
        System.out.println("\nMatrix 2:");
        for (int[] row : matrix2) {
            for (int num : row) {
                System.out.print(num + "\t");
            }
            System.out.println();
        }

        // Find common elements and store in result matrix
        int[][] commonMatrix = new int[rows][cols];
        boolean[][] printed = new boolean[rows][cols]; // track if printed already

        System.out.println("\nCommon Elements Matrix:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                boolean found = false;
                for (int x = 0; x < rows; x++) {
                    for (int y = 0; y < cols; y++) {
                        if (matrix1[i][j] == matrix2[x][y]) {
                            found = true;
                            break;
                        }
                    }
                }
                if (found && !printed[i][j]) {
                    commonMatrix[i][j] = matrix1[i][j];
                } else {
                    commonMatrix[i][j] = 0; // or any placeholder like -1
                }
                System.out.print(commonMatrix[i][j] + "\t");
            }
            System.out.println();
            scanner.close();
        }
    }
}