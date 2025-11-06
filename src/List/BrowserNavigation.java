package List;

import java.util.Scanner;
import java.util.Stack;

public class BrowserNavigation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<String> backStack = new Stack<>();
        Stack<String> forwardStack = new Stack<>();
        String current = null;
        while (true) {
            String input = sc.nextLine().trim();
            if (input.startsWith("visit")) {
                String url = input.substring(6);
                if (current != null) {
                    backStack.push(current);
                }
                current = url;
                forwardStack.clear();
                System.out.println(current);
            } else if (input.equalsIgnoreCase("back")) {
                if (!backStack.isEmpty()) {
                    forwardStack.push(current);
                    current = backStack.pop();
                    System.out.println(current);
                } else {
                    System.out.println("No previoius page");
                }
            } else if (input.equalsIgnoreCase("forward")) {
                if (!forwardStack.isEmpty()) {
                    backStack.push(current);
                    current = forwardStack.pop();
                    System.out.println(current);
                } else {
                    System.out.println("No forward page");
                }
            } else if (input.equalsIgnoreCase("exit")) {
                System.out.println("Existing Browser...");
                break;
            } else {
                System.out.println("Invalid command!");
            }
        }
        sc.close();
    }
}
