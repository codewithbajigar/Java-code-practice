sealed class A permits C{
    String s;
    A(String n){
        s=n;
    }
}
final class B{

}

class S{
    public static void main(String[] args) {
        B n=new B();
        
    }
}