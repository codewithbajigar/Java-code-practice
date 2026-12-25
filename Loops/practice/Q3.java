package Loops.practice;
// write a java program to find the smallest largest among three numbers using nested if.

import java.util.Scanner;

public class Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number:");
        int a = sc.nextInt();
        System.out.println("Enter second number:");
        int b = sc.nextInt();
        System.out.println("Enter third number:");
        int c = sc.nextInt();
        if(a>b){
            if(a>c){
                System.out.println("A is greater.");
            }
        }
        else if(b>a){
            if(b>c){
                System.out.println("B is greater.");
            }
            else{
                System.out.println("C is greater.");
            }
        }
        else{
            System.out.println("C is greater.");
        }
    }    
}
