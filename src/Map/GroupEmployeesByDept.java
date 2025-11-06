package Map;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class GroupEmployeesByDept {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<String, List<String>> deptMap = new HashMap<>();
        System.out.println("Enter number of employees: ");
        int n = sc.nextInt();
        sc.nextLine();
        for(int i = 0; i < n; i++) {
            System.out.println("Enter employee name: ");
            String name = sc.nextLine();
            System.out.println("Enter department: ");
            String dept = sc.nextLine();

            deptMap.computeIfAbsent(dept, k -> new ArrayList<>()).add(name);
        }
        System.out.println("\nEmployees Grouped byDepartment: ");
        for(Map.Entry<String, List<String>> entry : deptMap.entrySet()){
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
        sc.close();
    }
}
