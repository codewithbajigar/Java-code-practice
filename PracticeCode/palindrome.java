package PracticeCode;
import java.util.Scanner;

public class palindrome {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a String :");
        String str =sc.next();
        String rev =new StringBuilder(str).reverse().toString();
        if(str.equals(rev)){
            System.out.println(str +" is palendrome String.");

        }
        else{
            System.out.println(str +" in not palendrome String.");
        }
        sc.close();
    }
}
