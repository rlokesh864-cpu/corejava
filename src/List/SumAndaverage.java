package List;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SumAndaverage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> numbers = new ArrayList<>();

        System.out.println("Enter how many numbers you want to add: ");
        int n = sc.nextInt();

        for(int i = 0; i < n; i++) {
            System.out.println("Enter number" + (i + 1) + " : ");
            int num = sc.nextInt();
            numbers.add(num);
        }
        int sum = 0;
        for(int num : numbers) {
            sum += num;
        }
        double average = (double) sum / numbers.size();

        System.out.println("\nNUmbers in the list: " + numbers);
        System.out.println("Sum of the elements: " + sum);
        System.out.println("Average of the elements: " + average);
        sc.close();
    }
}
