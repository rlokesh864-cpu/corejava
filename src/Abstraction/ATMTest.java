package Abstraction;

import java.util.Scanner;

public class ATMTest {
    public static void main(String[] args) {
        Scanner scanner  =new Scanner(System.in);
        BankATM atm = new BankATM();

        while (true) {
            System.out.println("\n1. Deposit\n2. Withdraw\n3. Check Balance\n4. Exit");

            System.out.println("Enter choice: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Enter amount to deposit:");
                    double d = scanner.nextDouble();
                    atm.deposit(d);
                    break;
                case 2:
                    System.out.println("Enter amount to withdraw: ");
                    double w = scanner.nextDouble();
                    atm.withdraw(w); 
                    break;
                case 3:
                    atm.checkBalance();
                    break;
                case 4:
                    System.out.println("Thank you!");   
                    scanner.close();
                    return;            
                    default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
