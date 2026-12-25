package Methods;

import java.util.Scanner;

public class Q5 {
    public static void main(String[] args) {
        
    Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number");
        int n=sc.nextInt();
        int f=1;
        for(int i=1;i<=n;i++){
            f*=i;
        }
        System.out.println("Factorial:"+f);
        sc.close();
    }
}
