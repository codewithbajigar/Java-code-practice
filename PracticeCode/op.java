package PracticeCode;

import java.util.Scanner;
public class op {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter  first number :");
        Double a =sc.nextDouble();
        System.out.print("Enter second number :");
        Double b =sc.nextDouble();
        System.out.println("Sum of "+a+" +" +b+ " = " +(a+b));
        System.out.println("sub of "+a+" - " +b+ " = " +(a-b));   
        System.out.println("mul of "+a+" * " +b+ " = " +(a*b));
        System.out.println("div of "+a+" / " +b+ " = " +(a/b));
        System.out.println("mod of "+a+" % " +b+ " = " +(a%b));
        sc.close();
    
    }
   

    
}