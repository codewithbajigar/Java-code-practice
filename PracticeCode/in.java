package PracticeCode;
public class in {
    public static void main(String[] args) {
        A obj=new A();
        A.B obj1=obj.new B();
        C newC=new C();
        System.out.println(obj instanceof A);
        System.out.println(obj1 instanceof A.B);
        System.out.println(newC instanceof C);
        System.out.println(newC instanceof A);

    }
}

class A{
    public  void  det(){
        System.out.println("Student Name:");
    }
    class B{
        void Hello(){
            System.out.println("Hello");
        }
    }
}
class C extends A{
        void Bye(){
            System.out.println("BYE");
        }
    }
