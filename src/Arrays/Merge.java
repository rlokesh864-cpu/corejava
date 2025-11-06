package Arrays;
import java.util.Scanner;

public class Merge {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter number of elements in first array: ");
        int n1 = scanner.nextInt();
        scanner.nextLine();
        
        String[] array1 = new String[n1];
        System.out.println(" Enter " + n1 + " elements for first array: ");
        for(int i = 0;i < n1; i++){
            array1[i] = scanner.nextLine();
        }
        System.out.println("Enter the number of elements in second array: ");
        int n2 = scanner.nextInt();
        scanner.nextLine();

        String[] array2 = new String[n2];
        System.out.println(" Enter " + n2 + " elements for second array: ");
        for(int i = 0;i < n2; i++){
            array2[i] = scanner.nextLine();
        }
        String[] mergedArray = new String[n1 + n2];
        for(int i = 0;i < n1; i++){
            mergedArray[i] = array1[i];
        }
        for(int i = 0;i < n2; i++){
            mergedArray[n1 + i] = array2[i];
        }
        System.out.println("Merged Array:[");
        for(int i = 0;i < mergedArray.length;i++){
            System.out.println("\"" + mergedArray[i] + "\"");
            if (i < mergedArray.length - 1) {
                System.out.println(", ");
                
            }
        }
        System.out.println(" ] ");
        scanner.close();
    }
}

