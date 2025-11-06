package Abstract;

import java.util.Scanner;

public class AbstractDemo2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your Choice (car/bike): ");
        String choice = scanner.nextLine();

        Vehicle v;
        if (choice.equalsIgnoreCase("car")) {
            v = new Car();
        } else {
            v = new Bike() {
                
            };  
        }

        v.start();
        scanner.close();
    }
}
