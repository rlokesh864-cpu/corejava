package List;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MergeList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> list1 = new ArrayList<>();
        List<Integer> list2 = new ArrayList<>();

        System.out.println("Enter how many numbers for List1: ");
        int n1 = sc.nextInt();

        for(int i = 0; i < n1; i++){
            System.out.println("Enter number" + (i + 1) + "for List1: ");
            list1.add(sc.nextInt());
        }
        System.out.println("\nEnter how many numbers for List2: ");
        int n2 = sc.nextInt();

        for(int i = 0; i < n2; i++) {
            System.out.println("Enter number" + (i + 1) + "for List2: ");
            list2.add(sc.nextInt());
        }
        List<Integer> mergedList = new ArrayList<>(list1);
        mergedList.addAll(list2);

        System.out.println("\nList 1: " + list1);
        System.out.println("List 2: " + list2);
        System.out.println("Merged List: " + mergedList);
        sc.close();
    }
}
