package PracticeCode;
public class Inner_Outer {
    public static void main(String[] args) {
        Outer.Inner inner=new Outer.Inner();
        inner.Hey();
        
    }
    
}

class Outer{
    static class Inner{
        void Hey(){
            System.out.println("Hey Hello");
        }
    }

}