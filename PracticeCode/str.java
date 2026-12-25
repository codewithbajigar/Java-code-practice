package PracticeCode;
import java.util.Scanner;
public class str {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age = scan.nextInt();
        System.out.print("Enter your marks: ");
        double marks = scan.nextDouble();
        scan.nextLine();
        System.out.print("Enter your full name: ");
        String name = scan.nextLine();
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Marks: " + marks);
        scan.close();
        
    }
}