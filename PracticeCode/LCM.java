import java.util.Scanner;
// Write a java program to find the LCM of two numbers using the while loop.
public class LCM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number : ");
        int a = sc.nextInt();
        int a1 = a;
        System.out.print("Enter second number : ");
        int b = sc.nextInt();
        int b1 = b;
        while (b != 0) {

            int temp = b;
            b = a%b;
            a = temp;
            
        }
        System.out.println("LCM :"+(a1*b1)/a);
        sc.close();
    }
}
