package ArraysAndVectorPractice.ArrayAndVectorPractice;
// nesting method
class Demo{
    void  first(){
        System.out.println("First function.");
        second();
    }
    void second(){
        System.out.println("second funtion.");
    }
}
public class Q7 {
    public static void main(String[] args) {
        Demo d = new Demo();
        d.first();
    }
}
