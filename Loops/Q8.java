package Loops;

import java.util.Scanner;

// Simple calculator using the switch statement
public class Q8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number:");
        int a = sc.nextInt();
        System.out.print("Enter operator (+,-,*,/,%):");
        char ch = sc.next().charAt(0);
        System.out.print("Enter second number:");
        int b = sc.nextInt();
        switch (ch) {
            case '+':
                System.out.println("Sum:"+(a+b));
                break;
            case '-':
                System.out.println("Sub:"+(a-b));
                break;
            case '*':
                System.out.println("Mul:"+(a*b));
                break;
            case '/':
                System.out.println("Div:"+(a/b));
                break;
            case '%':
                System.out.println("Mod:"+(a%b));
                break;
        
            default:
                System.out.println("Invalid Operator");
                break;
        }

    }
}
