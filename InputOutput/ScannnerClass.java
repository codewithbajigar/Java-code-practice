import java.util.*;
public class ScannnerClass {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter Your name : ");
        String str = sc.nextLine();
        System.out.print("Enter your age : ");
        int age = sc.nextInt();
        System.out.print("Enter your marks : ");
        double d = sc.nextDouble();
        System.out.print("Enter your Greade : ");
        char ch = sc.next().charAt(0);
        System.out.println(str);
        System.out.println(age);
        System.out.println(d);
        System.out.println(ch);
        sc.close();
    }
}
