package PracticeCode;
import java.util.Scanner;

public class Excep {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 1st number :");
        int n=sc.nextInt();
        System.out.println("Enter 2nd number :");
        int n1=sc.nextInt();
        try{
            int div=n/n1;
            System.out.println("DIVIDE");
            
        }
        catch(Exception e){
            System.out.println("Can not divide by zero.");

        }
        sc.close();
    }
}
