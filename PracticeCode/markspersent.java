package PracticeCode;
import java.util.Scanner;
public class markspersent {
    public static void main(String[] args) {
        Scanner mk=new Scanner(System.in);
        System.out.print("Enter your total marks :");
        double total=mk.nextDouble();
        double per=(total/500)*100;
        System.out.println("Percentage:"+per);
        mk.close();
    }
    
}
