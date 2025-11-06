package TypeInference;

import java.util.Scanner;

public class StringArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("How many names?");
        var n = scanner.nextInt();
        scanner.nextLine();

        var names = new String[n];

        for(var i = 0; i < n; i++){
            System.out.println("Enter name" + (i  + 1) + " : ");
            names[i] = scanner.nextLine();
        }
        System.out.println("Names entered: ");
        for(var name : names){
            System.out.println(name);
        }
        scanner.close();
    }
}
