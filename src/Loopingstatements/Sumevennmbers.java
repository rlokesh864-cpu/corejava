package Loopingstatements;

public class Sumevennmbers {
    public static void main(String[] args) {
        int i = 40;
        int sum = 0;
      // for(int i = 40;i <= 80; i += 2){
      while (i <= 80) {
        if (i % 2 == 0) {
            sum += i;   
        }
          i++;
      }
        System.out.println("sum of even numbers between 40 and 80 is: " + sum);
    }
    
}
