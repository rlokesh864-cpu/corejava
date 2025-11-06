package Programs;

public class Bank {
    static int currentBalance = 10000;
    public static void greetCustomer() {
        System.out.println("Hello, Welcome to the banking application");
    }
    public void deposit(int amount)  {
        currentBalance = currentBalance + amount;
        System.out.println("Amount is deposited successfully");
    }
    public static void withdrawl(int amount)  {
        currentBalance = currentBalance - amount;
        System.out.println("Amount withdrawl successfully");
    }
    public int currentBalance()  {
        return currentBalance;
    }
    public static void main(String[] args) {   
        Bank bank = new Bank();
        greetCustomer();
        System.out.println("current balance is : "+bank.currentBalance());
        bank.deposit(5000);
        System.out.println("current balance is : "+bank.currentBalance());
        withdrawl(2000);
        System.out.println("current balance is : "+bank.currentBalance());

    }
}
