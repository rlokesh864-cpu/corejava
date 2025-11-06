package Encapsulation;

import java.util.Scanner;

public class BankAccount {
    private String accountHolder;
    private double balance;
    public void setAccountHolder(String name){
        accountHolder = name;
    }
    public String getAccountHolder(){
        return accountHolder;
    }
    public void deposit(double amount){
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        }else{
            System.out.println("Invalid deposit amount.");
        }
    }
    public void withdraw(double amount){
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        }else {
            System.out.println("Invalid withdrawl or insufficient balance.");
        }
    } 
    public double getBalance(){
        return balance;
    }    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BankAccount account = new BankAccount();
        System.err.println("Enter account holder name: ");
        String name = scanner.nextLine();
        account.setAccountHolder(name);
        System.out.println("Enter deposit amount: ");

        double deposit = scanner.nextDouble();
        account.deposit(deposit);

        System.out.println("Account Holder: " + account.getAccountHolder());
        System.out.println("Balance: " + account.getBalance());
        scanner.close();
    }
}
