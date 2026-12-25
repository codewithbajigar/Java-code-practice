package PracticeCode;

import java.util.Scanner;
public class average {
    public static void main(String[] args) {
        Scanner SC =new Scanner(System.in);
        System.out.print("Enter five number:");
        Double A=SC.nextDouble();
        Double B=SC.nextDouble();
        Double C=SC.nextDouble();
        Double D=SC.nextDouble();
        Double E=SC.nextDouble();
        Double average=(A+B+C+D+E)/5;
        System.out.println("Average = "+average) ;
        SC.close();

        
    }
}
