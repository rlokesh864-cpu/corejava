package TypeInference;

import java.util.Scanner;

public class Input {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter an integer: ");
        var number = scanner.nextLine();
        System.out.println("Enetr your name: ");
        var name = scanner.nextLine();
        System.out.println("Enter price: ");
        var price = scanner.nextDouble();
        System.out.println("Is the item available (true/false)?");
        var isAvailable = scanner.hasNextBoolean();
        System.out.println("Number: " + number);
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
        System.out.println("Avaialble: " + isAvailable);
        scanner.close();
    }

}
