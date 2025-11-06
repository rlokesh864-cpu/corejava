package AccessModifiers;

import java.util.Scanner;

public class PrivateExample {
    private int number;
    private void display(){
        System.out.println("Private Method: Number = " + number);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        PrivateExample obj = new PrivateExample();
        System.out.println("Enter a number: ");
        obj.number = scanner.nextInt();
        obj.display();
        scanner.close();
    }

}
