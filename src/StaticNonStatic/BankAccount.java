package StaticNonStatic;

public class BankAccount {
    static double interestRate = 4.5;
    double balance;

    BankAccount(double balance){
        this.balance = balance;
    }
    void showDetails(){
        System.out.println("Balance: " + balance + " , Interest Rate: " + interestRate + "%");
    }
    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount(100000);
        BankAccount acc2 = new BankAccount(250000);

        acc1.showDetails();
        acc2.showDetails();
    }

}
