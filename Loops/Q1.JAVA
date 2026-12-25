// Check whether a no is positive using simple if statement
import java.util.*;
class Q1{
    public static void main(String a[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number:");
        int n=sc.nextInt();
        if(n>0){
            System.out.println("Positive.");
        }
        sc.close();
    }
}