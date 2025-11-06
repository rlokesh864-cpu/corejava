package Abstract;

import java.util.Scanner;

public class AbsractDemo4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Choose Bank(SBI/HDFC): ");
        String choice = scanner.nextLine();

        Bank b;
        if (choice.equalsIgnoreCase("SBI")) {
            b = new SBI();
            b.bankName("SBI");
        }
        else {
            b = new HDFC();
            b.bankName("HDFC");
        }
        b.rateOfInterest();
        scanner.close();
    }
}
