package PracticeCode;
import java.util.Scanner;
public class positive_negative {

    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter a number: ");
    int n = sc.nextInt();
    if (n > 0)
        System.out.println("Your numbere is Positive Number.");
    else if (n < 0)
        System.out.println("Your number is Negative Number.");
    else
        System.out.println("Your number is Zero.");
    sc.close();
    }
}
