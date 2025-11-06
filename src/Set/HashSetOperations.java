package Set;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class HashSetOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Set<Integer> set = new HashSet<>();
        while (true) {
            System.out.println("\n1.Add 2.Remove 3.Display 4.Exit");
            System.out.println("Enter choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                System.out.println("Enter element to add: ");
                int val = sc.nextInt();
                if (set.add(val)) {
                    System.out.println(val + " added.");
                } else {
                    System.out.println(val + " already exists!");
                }
                    break;
                    case 2:
                    System.out.println("Enter element to remove: ");
                    int rem = sc.nextInt();
                    if (set.remove(rem)) {
                        System.out.println(rem + " removed.");
                    } else {
                        System.out.println(rem + " not found!");
                    }
                    break;
                    case 3:
                    System.out.println("Set: " + set);
                    break;
                    case 4:
                    sc.close();
                    return;
                default:
                System.out.println("Invalid choice!");
            }
        }
    }
}
