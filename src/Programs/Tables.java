package Programs;

public class Tables {
    public static void main(String[] args) {
        for (int i = 6; i <= 15; i++){
            System.out.println("Multiplicaion Table of " + i + " : ");
            for(int j = 1; j <= 10; j++){
                System.out.println(i + " x " + j + " = " + (i * j));
            }
            System.out.println();
        }
    }
}
