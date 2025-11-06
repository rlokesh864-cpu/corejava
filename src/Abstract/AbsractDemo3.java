package Abstract;

import java.util.Scanner;

public class AbsractDemo3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter name: ");
        String name = scanner.nextLine();

        System.out.println("Enter age: ");
        int age = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Enter course: ");
        String course = scanner.nextLine();

        Person person = new Student(name, age, course);
        person.display();
        scanner.close();
    }
}
