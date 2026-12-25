import java.util.Scanner;

public class Hcf {
    public  static int hcf(int a,int b){
        if(a==0) return b;
        return hcf(b%a, a);
    }
    public static void main(String[] a){
        Scanner n=new Scanner(System.in);
        System.out.print("Enter number first:");
        int c=n.nextInt();
        System.out.print("Enter number second:");
        int b=n.nextInt();
        int ans=hcf(c, b);
        System.out.println(ans);

    }
}
