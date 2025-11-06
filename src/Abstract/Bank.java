package Abstract;

abstract class Bank {
    abstract void rateOfInterest();

    void bankName(String name){
        System.out.println("Bank Name: " + name);
    }
}
