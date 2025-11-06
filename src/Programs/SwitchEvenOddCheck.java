package Programs;

import java.util.Scanner;

public class SwitchEvenOddCheck {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int number = scanner.nextInt();
        switch (number % 2 ){
            case 0:
            System.out.println(number + " is Even. ");
            break;
            case 1:
            case -1:
            System.out.println(number + " is Odd. ");
            break;
        }
        scanner.close();
    }
    
}
