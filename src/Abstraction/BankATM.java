package Abstraction;

class BankATM extends ATM{
    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient Balance!");
        }
    }
    void deposit(double amount){
        balance += amount;
        System.out.println("Deposited: " + amount);
    }
}
