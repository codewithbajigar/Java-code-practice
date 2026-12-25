package Loops;
// leap year or not leap year using nested if.

import java.util.Scanner;

public class Q7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a year:");
        int year = sc.nextInt();
        if(year%4 == 0 ){
            if( year%100 !=0){
                System.out.println("Leap Year");
            }
            else{
                System.out.println("Not Leap Year.");
            }
        }
        else{
            System.out.println("Not Leap Year.");
        }
        sc.close();
    }

}
