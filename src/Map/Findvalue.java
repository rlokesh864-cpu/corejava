package Map;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Findvalue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<Integer, String> students = new HashMap<>();

        students.put(101, "Lokesh");
        students.put(102, "Karthik");
        students.put(103, "Sandheep");

        System.out.println("Enter roll number to search: ");
        int roll = sc.nextInt();
        if (students.containsKey(roll)) {
            System.out.println("Student: " + students.get(roll));
        } else {
            System.out.println("Roll number not found!");
        }
        sc.close();
    }
}
