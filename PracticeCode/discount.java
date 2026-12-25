package PracticeCode;
import java.util.Scanner;

public class discount {
    
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter your total amount $");
        float price =sc.nextFloat();
        System.out.print("Enter your discount :");
        float discount=sc.nextFloat();

        float total=price-((price*discount)/100);
        System.out.println("Total bill = $"+total);
        sc.close();

        
    }
}
