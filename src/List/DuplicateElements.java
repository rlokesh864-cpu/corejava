package List;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class DuplicateElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter elements seperated: ");
        String input = sc.nextLine();
        String[] items = input.split("[, \\s]");

        Map<String, Integer> freqMap = new LinkedHashMap<>();
        for(String item : items) {
            freqMap.put(item,freqMap.getOrDefault(item, 0) + 1);
        }
        System.out.println("\nDuplicate elements with counts: ");
        boolean found = false;
        for (Map.Entry<String, Integer> entry : freqMap.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println(entry.getKey() + " - " + entry.getValue());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No duplicates found.");
        }
        sc.close();
    }
}
