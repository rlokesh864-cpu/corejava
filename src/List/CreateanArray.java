package List;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class CreateanArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> numberList = new ArrayList<>();

        System.out.println("Enter how many numbers you want to add: ");
        int n = sc.nextInt();
        System.out.println("Enter " + n + " numbers:");
        for(int i =0; i < n; i++) {
            numberList.add(sc.nextInt());
        }
        Integer[] numberArray  = numberList.toArray(new Integer[0]);

        System.out.println("Aray: " + Arrays.toString(numberArray));
        sc.close();
    }
}
