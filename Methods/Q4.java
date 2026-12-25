package Methods;

import java.util.Scanner;

public class Q4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number");
        int n=sc.nextInt();
        var v=1;
        System.out.println("============= Table of "+n+" =========");;
        while(v<=10){
            System.out.println("\t"+n+" X "+v+" = "+v*n);
            v++;
        }
        sc.close();
    }
}
