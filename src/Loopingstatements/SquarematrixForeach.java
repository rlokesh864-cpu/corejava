package Loopingstatements;

import java.util.Scanner;

public class SquarematrixForeach {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter number of rows: ");
        int rows = scanner.nextInt();
        System.out.println("Enter number of columns: ");
        int cols = scanner.nextInt();

        int[][] original =  new int[rows][cols];
        int[][] squared =  new int[rows][cols];

        System.out.println("Enter elements of the matrix: ");
        for(int i = 0; i < rows; i++){
            for(int j = 0; j < cols; j++){
                original[i][j] = scanner.nextInt();
                squared[i][j] = original[i][j] * original[i][j];
            }
        }
        System.out.println("\nOriginal Matrix: ");
        for(int[] row : original){
            for(int value : row){
                System.out.print(value + "\t");
            }
            System.out.println();
        }
         System.out.println("\nSquared Matrix: ");
        for(int[] row : squared){
            for(int value : row){
                System.out.print(value + "\t");
            }
            System.out.println();
            scanner.close();
        }
    }
}
