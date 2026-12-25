package PracticeCode;
import java.util.Scanner;

class Reverse{
    public  static int reverse(int n,int r){
        if(n==0) return r;
        return reverse(n/10,r*10+(n%10));
    }
    public static void main(String[] a){
        Scanner n=new Scanner(System.in);
        System.out.println("Enter number for reverse:");
        System.out.println(reverse(n.nextInt(), 0));

    }
}