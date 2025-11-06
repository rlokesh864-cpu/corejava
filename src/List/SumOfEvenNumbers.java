package List;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SumOfEvenNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> numbers = new ArrayList<>();

        System.out.println("Enter how many numbers you want to add: ");
        int n = sc.nextInt();
        for(int i = 1; i < n; i++) {
            System.out.println("Enter number" + (i + 1) + " : ");
            numbers.add(sc.nextInt());
        }
        int sum = 0;
        for(int num : numbers) {
            if (num % 2 == 0) {
                sum += num;
            }
        }
        System.out.println("\nNumbers in the list: " + numbers);
        System.out.println("Sum of even numbers: " + sum);
        sc.close();
    }
}
