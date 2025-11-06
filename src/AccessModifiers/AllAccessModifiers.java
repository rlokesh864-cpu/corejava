package AccessModifiers;

import java.util.Scanner;

public class AllAccessModifiers {
    private int a;
    int b;
    protected int c;
    public int d;

    private void privateMethod(){
        System.out.println("Private: " + a);
    }
    void defaultMethod(){
        System.out.println("Default: " + b);
    }
    protected void protectedmethod(){
        System.out.println("Protected:" + c);
    }
    public void publicMethod(){
        System.out.println("Public: " + d);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AllAccessModifiers obj = new AllAccessModifiers();

        System.out.println("Enter private value: ");
        obj.a = scanner.nextInt();

        System.out.println("Enter default value: ");
        obj.b = scanner.nextInt();

        System.out.println("Enter protected value: ");
        obj.c = scanner.nextInt();

        System.out.println("Enter public value: ");
        obj.d = scanner.nextInt();

        obj.privateMethod();
        obj.defaultMethod();
        obj.protectedmethod();
        obj.publicMethod();
        scanner.close();
    }

}
