package Programs;

import java.util.Scanner;

public class Switchdayname {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the day name: ");
        String day = scanner.nextLine().toLowerCase();
        switch (day) {
            case "sunday":
            case "saturday":
            System.out.println("Yayy, it's a weekend. ");
                break;
            case "monday":
            case "tuesday":
            case "wednesday":
            case "thrusday":
            case "friday":
            System.out.println("Uff, it's a weekday. ");      
            break; 
            default:
            System.out.println("Invalid Input");
                break;
        }
        scanner.close();
    }
    
}
