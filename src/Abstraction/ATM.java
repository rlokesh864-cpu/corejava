package Abstraction;

abstract class ATM {
    double balance = 1000;

    abstract void withdraw(double amount);
    abstract void deposit(double amount);
    void checkBalance(){
        System.out.println("Current Balance: " + balance);
    }
}
