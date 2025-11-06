package AccessModifiers;

public class DefaultExample {
    int number;
    void show(){
        System.out.println("Default Method: Number = " + number);
    }
    void input(int num){
        number = num;
    }
}
