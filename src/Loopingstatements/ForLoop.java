package Loopingstatements;

public class ForLoop {
    public static void main(String[] args) {
        int i;
        for( i = 0; i < 10;i+=2){
            System.out.println(i);
            i++;
        }
        System.out.println("loop executed for "+i+ "times");
    }
    
}
