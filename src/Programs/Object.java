package Programs;

public class Object {
    int i;
    int j;
    public Object(){
        i = 10;
        j = 20;
    }
    public Object(int i, int j){
        this.i = i;
        this.j = j;
    }
    public static void main(String[] args) {
        
        Object t1 = new Object();
        Object t2 = new Object(15,25);
        Object t3 = new Object(80,50);

        System.out.println(t1.add());
        System.out.println(t2.add());
        System.out.println(t3.add());

        System.out.println(t1 == t2);
        System.out.println(t2 == t3);
        System.out.println(t1 != t2);
        System.out.println(t2 != t3);
    }
    public int add()  {
        return i+j;
    }
     
}
