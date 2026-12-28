package ArraysAndVectorPractice.ArrayAndVectorPractice;
// class variable and method 
class Calculator{
    int a = 10, b = 20;
    void add(){
        System.out.println("Addition:"+(a+b));
    }
    void sub(){
        System.out.println("Addition:"+(a-b));
    }

}
public class Q2 {
    public static void main(String[] args) {
        Calculator c = new Calculator();
        c.add();
        c.sub();
    }
    
}
