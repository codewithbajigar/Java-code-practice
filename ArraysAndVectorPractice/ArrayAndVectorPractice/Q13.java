package ArraysAndVectorPractice.ArrayAndVectorPractice;
// class finalizer
class Finalizer{
    protected  void finalizer() throws Throwable{
        System.out.println("Finaze () method called obj its destroyed. ");
    }
}
public class Q13 {
    public static void main(String[] args) {
        Finalizer obj = new Finalizer();
        System.out.println("Obj created.");
        obj = null;
        System.out.println(obj);
        System.out.println("End of methodd.");
    }
}
