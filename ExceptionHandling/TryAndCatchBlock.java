
public class TryAndCatchBlock {
    public static void main(String[] args) {
        int a = 10;
        int b = 0;
        try{
            int ans = a/b;
            System.out.println("Answer : "+ans);
        }
        catch(ArithmeticException e){
            System.out.println("Error , can't divide by Zero.");
        }
        System.out.println("Program continue...");
    }
}
