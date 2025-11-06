package Programs;

public class Constructors {
    public int i;
    public static void main(String[] args) {
       Constructors constructors = new Constructors(26);
       System.out.println(constructors.i); 
    }
    public Constructors(){
        i = 25;
        System.out.println("Constructor is called");
    }
        public Constructors(int a){
            i = a;
        } 
}
