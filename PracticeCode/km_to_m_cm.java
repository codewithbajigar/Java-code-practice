package PracticeCode;
import java.util.Scanner;

public class km_to_m_cm {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("Entre distance in kilometers:");
        double km=sc.nextDouble();
        System.out.println("Meters ="+(km*1000));
        System.out.print("Centimeters ="+(km*100000));
        sc.close();
    }
}
