// Write a java program to print all prim numbers between 1 to 100 using nested loops.

import java.util.Scanner;

public class Prime {
    public static void main(String[] args) {
        int i = 2;
        while (i<=100) {
            int j = 2;
            boolean isPrime = true;
            while(j*j<=i){
                if(i%j == 0){
                    isPrime = false;
                    break;
                }
                j++;
            }
            if (isPrime) {
                System.out.println("->"+i);
            }
            i++;
        }
    }
    
}
