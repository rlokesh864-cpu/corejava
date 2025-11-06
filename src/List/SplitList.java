package List;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SplitList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> numbers = new ArrayList<>();

        System.out.println("Enter how many numbers you want to add: ");
        int n = sc.nextInt();
        for(int i = 0; i < n; i++) {
            System.out.println("Enter number " + (i + 1) + " : ");
            numbers.add(sc.nextInt());
        }
        int mid = numbers.size() / 2;

        List<Integer> firstHalf = new ArrayList<>(numbers.subList(0,mid));
        List<Integer> secondHalf = new ArrayList<>(numbers.subList(mid,numbers.size()));

        System.out.println("\nOriginal List: " + numbers);
        System.out.println("First Half" + firstHalf);
        System.out.println("Second Half" + secondHalf);
        sc.close();
    }
}
