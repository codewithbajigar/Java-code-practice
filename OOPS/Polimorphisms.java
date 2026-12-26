class A{
    void diplay(){
        System.out.println("This is A class.");
    }
}
class B extends A{
    void diplay(){
        System.out.println("This is B class.");
    }
}
public class Polimorphisms {
    static int add(int a, int b){
        return a+b;
    }
    static int add(int a, int b,int c){
        return a+b+c;
    }
    static double add(double a, double b){
        return a+b;
    }
    public static void main(String[] args){
        System.out.println(add(10, 10));
        System.out.println(add(10.4, 30.4));
        System.out.println(add(10,27, 30));
        B obj = new B();
        obj.diplay();
    }
}
