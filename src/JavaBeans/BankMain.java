package JavaBeans;

public class BankMain {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();

        account.setAccountNumber("8675635464");
        account.setAccountHolder("Lokesh");
        account.setBalance(500000);
        System.out.println("Account Number: " + account.getAccountNumber());
        System.out.println("Account Holder: " + account.getAccountHolder());
        System.out.println("Balance: " + account.getBalance());
    }
}
