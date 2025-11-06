package AccessModifiers;

public class ProtectedExample {
    protected int number;
    protected void display(){
        System.out.println("Protected Method: Number = " + number);
    } 
    protected void input(int num){
        number = num;
    }

}
