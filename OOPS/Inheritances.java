class Parent{
    void parentMethod(){
        System.out.println("This is parent method");
    }
}
class Child extends Parent{
    void childMethod(){
        System.out.println("This is child method");
    }
}
public class Inheritances {
    public static void main(String[] args) {
        Child child = new Child();
        child.parentMethod();
        child.childMethod();
    }
}
