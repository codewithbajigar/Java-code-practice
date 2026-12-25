package PracticeCode;
@FunctionalInterface 
interface name{
    // void call();
    int sum(int a,int b);

    
}

public class lam {
    public static void main(String[] args) {
        // name m=()->System.out.println("Manoranjan kumar");

        name s=(a,b)->a+b;
        // m.call();
        System.out.println(s.sum(10, 200));
        
    }
}
