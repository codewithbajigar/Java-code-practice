package Methods;

import java.util.Scanner;

public class Table {
    public static void table(int n){
        var v=1;
        System.out.println("============= Table of "+n+" =========");;
        while(v<=10){
            System.out.println("\t"+n+" X "+v+" = "+v*n);
            v++;
        }
    }
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number");
        int n=sc.nextInt();
        table(n);
        sc.close();
    }
}
