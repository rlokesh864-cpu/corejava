package List;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CommonElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of elements in first list: ");
        int n1 = sc.nextInt();
        List<Integer> list1 = new ArrayList<>();
        System.out.println("Enter " + n1 + " elements for first list:");
        for(int i = 0; i < n1; i++) {
            list1.add(sc.nextInt());
        }
        System.out.println("Enter number of elements in second list: ");
        int n2 = sc.nextInt();
        List<Integer> list2 = new ArrayList<>();
        System.out.println("Enter " + n2 + "elements for second list:");
        for(int i = 0; i < n2; i++) {
            list2.add(sc.nextInt());
        }
        System.out.println("First List: " + list1);
        System.out.println("Second List: " + list2);

        List<Integer> common = new ArrayList<>(list1);
        common.retainAll(list2);
        System.out.println("Common Elements: " + common);
        sc.close();
    }
}
