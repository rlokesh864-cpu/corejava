package List;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class DuplicateNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of elements: ");
        int n = sc.nextInt();

        List<Integer> list = new ArrayList<>();
        System.out.println("Enter " + n + "elements:");
        for(int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }
        Map<Integer, Integer> freqMap = new HashMap<>();
        for (int num : list) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) +1);
        }
        int mostRepeated = list.get(0);
        int maxCount = 0;

        for(Map.Entry<Integer, Integer>entry : freqMap.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                mostRepeated = entry.getKey();
            }
        }
        System.out.println("Output: " + mostRepeated);
        sc.close();
    }
}
