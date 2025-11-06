package List;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class SortLList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> numberList = new ArrayList<>();
        System.out.println("Enter number of elements in the list: ");
        int n = sc.nextInt();
        System.out.println("Enter " + n + " element:");
        for(int i = 0; i < n; i++) {
            numberList.add(sc.nextInt());
        }
        System.out.println("Original List: " + numberList);

        Collections.sort(numberList);
        System.out.println("List in Ascending Order: " + numberList);
        Collections.sort(numberList,Collections.reverseOrder());
        System.out.println("List in Descending Order: " + numberList);
        sc.close();
    }
}
