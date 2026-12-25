import java.util.Scanner;

class demo1{

    public static void main(String[] arg){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter a:");
        int a=sc.nextInt();
        System.out.println("Enter b:");
        int b=sc.nextInt();

        // a>b a---b
        int result=a>b?a:b;
        System.out.println(result);
        
    }
}