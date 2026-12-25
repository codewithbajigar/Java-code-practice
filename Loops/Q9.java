package Loops;

import java.util.Scanner;

// find the largest of two number using conditional operator
public class Q9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number:");
        int a = sc.nextInt();
        System.out.println("Enter second number:");
        int b = sc.nextInt();
        int r = a>b?a:b;
        System.out.println("Greater number:"+r);
        sc.close();

    }
}
