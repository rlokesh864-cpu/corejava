package List;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DeleteListElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> list1 = new ArrayList<>();
        System.out.println("Enter number of elements in list1: ");
        int n1 = sc.nextInt();
        System.out.println("Enter " + n1 + " elements for list1");
        for(int i = 0; i < n1; i++) {
            list1.add(sc.nextInt());
        }
        List<Integer> list2 = new ArrayList<>();
        System.out.println("Enter number of elements in list2: ");
        int n2 = sc.nextInt();
        System.out.println("Enter " + n2 + " elements for list2");
        for(int i = 0; i < n2; i++) {
            list2.add(sc.nextInt());
        }
        list2.removeAll(list1);
        System.out.println("List2 after removing elements of limit1: " + list2);
        sc.close();
    }
}
