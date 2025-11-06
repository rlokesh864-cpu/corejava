package Polymorphism;

import java.util.Scanner;

public class BankDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BankAccount account;

        System.out.println("Enter account type (savings/current): ");
        String type = scanner.nextLine();

        if (type.equalsIgnoreCase("savings")) {
            account = new SavingsAccount();
        } else if (type.equalsIgnoreCase("Current")) {
            account = new CurrentAccount();
        } else {
            account = new BankAccount();
        }
        account.accountType();
        scanner.close();
    }
}
