package Loops;

import java.util.*;

public class Q3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter first number:");
        var a=sc.nextInt();
        System.out.print("Enter scond number");
        var b=sc.nextInt();
        System.out.println("Greater number:"+(a>b?a:b));
        sc.close();
    }
}
