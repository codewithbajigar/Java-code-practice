package PracticeCode;
import java.util.Scanner;

public class com_interest {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter principal:");
        double p=sc.nextDouble();
        System.out.print("Enter Rate:");
        double r=sc.nextDouble();
        System.out.print("Enter Time(in years):");
        double t=sc.nextDouble();
        double amount =p*Math.pow(1+r/100, t);
        double ci=amount-p;
        System.out.printf("Compound interest:%.2f%n",ci);
        System.out.printf("Total amount :%.2f%n",amount);
        sc.close();
    }
}

