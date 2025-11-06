package TypeInference;

import java.util.Scanner;

public class ConditionalStatement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a number: ");
        var num = scanner.nextInt();

        if (num % 2 == 0) {
            System.out.println(num + "is even");
        }
        else{
            System.out.println(num + "is odd");
        }
        scanner.close();
    }

}
