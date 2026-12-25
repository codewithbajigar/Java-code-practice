package Loops;
// failed and pass using the else - if ledder
import java.util.Scanner;

public class Q5 {
     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Your marks:");
        int n=sc.nextInt();
        if(n<0 || n>100){
            System.out.println("invald number");
        }
        else if(n>=33){
            System.out.println("pass");
        }
        else{
            System.out.println("fail");
        }
        sc.close();
    }
}
