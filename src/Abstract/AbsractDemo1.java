package Abstract;

import java.util.Scanner;

public class AbsractDemo1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Shape shape = new Circle();
        shape.draw();
        scanner.close();
    }
}
