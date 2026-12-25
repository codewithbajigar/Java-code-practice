package PracticeCode;
import java.util.Scanner;
public class datefind {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter number of days: ");
    int days = sc.nextInt();
    int years = days / 365;
    int weeks = (days % 365) / 7;
    int remDays = (days % 365) % 7;
    System.out.println(years + " Year, " + weeks + " Week, " + remDays + " Day");
    sc.close();
    }
    }
