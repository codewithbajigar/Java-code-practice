package PracticeCode;
import java.util.Scanner;
class inputmydetails{
    public static void main(String[] args) {          
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter your Name: ");
        String name =sc.nextLine();
        System.out.print("Enter your Age: ");
        int age =sc.nextInt();
        System.out.print("Enter your City: ");
        String city =sc.next();
        System.out.print("Enter your college Name: ");
        String college =sc.next();
        System.out.print("Enter your Roll Number : ");
        int roll =sc.nextInt();
        // System.out.print("Enter your session: ");
        // String session=sc.nextLine();
        System.out.println("\nName :"+name);
        System.out.println("Age :"+age);
        System.out.println("city :"+city);
        System.out.println("College name  :"+college);
        System.out.println("Roll number :"+roll);
//System.out.println("session :"+session);
        sc.close();



    }

}
