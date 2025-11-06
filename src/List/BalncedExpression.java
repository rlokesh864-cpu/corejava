package List;

import java.util.Scanner;
import java.util.Stack;

public class BalncedExpression {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an expressio: ");
        String expression = sc.nextLine();
        if (isBalanced(expression)) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
        sc.close();
    }
    public static boolean isBalanced(String exp) {
        Stack<Character> stack = new Stack<>();
        for (char ch : exp.toCharArray())
        {
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            }
            else if (ch == ')' || ch == '}'|| ch == ']') {
                if (stack.isEmpty()) 
                return false;
                char top = stack.pop();
                if (!matches(top, ch)) 
                return false;
            }
        }
        
                return stack.isEmpty();
    }
    public static boolean matches(char open, char close) {
        return(open == '(' && close == ')') || 
        (open == '{' && close == '}') ||
        (open == '[' && close == ']');
    }
}
