package PracticeCode;
import java.util.Scanner;

public class convert_h_to_min_sec {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter hour:");

        int hour=sc.nextInt();
        System.err.println("Minutes :"+(hour*60));
    
        System.out.println("Seconds :"+(hour*3600));
        sc.close();
    }

}
