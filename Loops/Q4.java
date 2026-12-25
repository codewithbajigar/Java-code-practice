package Loops;

import java.util.Scanner;

public class Q4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter first number:");
        int a=sc.nextInt();
        System.out.print("Enter scond number:");
        int b=sc.nextInt();
        System.out.print("Enter third number:");
        int c=sc.nextInt();
       System.out.println("Largest number:"+((a > b && a > c) ? a : (b > a && b > c) ? b : c));
       sc.close();
    }
}
