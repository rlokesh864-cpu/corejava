package Programs;

import java.util.Scanner;

public class Studentresults {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the student's marks(0 100): ");
        int marks = scanner.nextInt();
        if(marks >= 85){
            System.out.println("First class");
        }
        else if (marks >= 70) {
            System.out.println("Second class");
        }
        else if (marks >= 35) {
            System.out.println("Third class");
        }
        else if (marks <= 34){
            System.out.println("Fail");
        }
        scanner.close();
    }
}
