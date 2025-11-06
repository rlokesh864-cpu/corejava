package Programs;

import java.util.Scanner;

public class Dayname {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the day name: ");
        String day = scanner.nextLine();
        if (day.equals("monday")){
             System.out.println("Uff, it's a weekday: ");
        }
        else if (day.equals("tuesday")) {
            System.out.println("Uff, it's a weekday: ");
            
        }
        else if (day.equals("wednesday")){
            System.out.println("Uff, it's a weekday: ");
        }
        else if (day.equals("thrusday")){
            System.out.println("Uff, it's a weekday: ");
        }
         else if (day.equals("friday")){
            System.out.println("Uff, it's a weekday: ");
        }
         else if (day.equals("saturday")){
            System.out.println("Yayy, it's a weekend: ");
        }
         else if (day.equals("sunday")){
            System.out.println("Yayy, it's a weekend: ");
        }
        scanner.close();
    }

}
