package AccessModifiers;

public class PublicExample {
    public int number;
    public void display(){
        System.out.println("Public Method: Number " + number);
    }
    public void input(int num){
        number = num;
    }

}
