package Methods;

import java.util.Scanner;

public class Q3 {
    public static void main(String[] args) {
        var v=1;
        
        var sum=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number");
        int n=sc.nextInt();
        while(v<=n){
            sum+=v;
            v++;
        }
        System.out.println("Sum of"+"n"+":"+sum);
        sc.close();
    }
}
