package PracticeCode;
import java.util.*;
class DigitalRoot{
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        System.out.print("Enter a Number:");
        int n=s.nextInt();
        int m=digitalRoot(n);
        System.out.printf("Digital Root of %d =%d",n,m);
        
    }
    public static int digitalRoot(int n){
            int rem;
            while (n>=10) {
                int sum=0;
                while(n>0){
                    rem=n%10;
                    sum+=rem;
                    n/=10;

                }
                n=sum;

            }
            return n;
        }
}