package List;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ELementPosition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> numberList = new ArrayList<>();
        System.out.println("Enter number of elements in th list: ");
        int n = sc.nextInt();
        System.out.println("Enter " + n + " elements:");
        for(int i = 0; i < n; i++) {
            numberList.add(sc.nextInt());
        }
        System.out.println("Enter the element to find: ");
        int element = sc.nextInt();
        int index = numberList.indexOf(element);
        if (index != -1) {
            System.out.println("Element " + element + " found at position: " + (index + 1));
        } else {
            System.out.println("Element " + element + " not found in the list.");
        }
        sc.close();
    }
}
