package List;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PrimeNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the limit: ");
        int limit = sc.nextInt();

        List<Integer> primeList = new ArrayList<>();
        for(int num = 2; num <= limit; num++) {
            if (isPrime(num)) {
                primeList.add(num);
            }
        }
        System.out.println("Prime numbers until" + limit + " : " + primeList);
        sc.close();
    }
    public static boolean isPrime(int n){
        if (n < 2) return false;
        for(int i = 2; i <= n/2; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}
