package Methods;
abstract class Abs{
    abstract void display(String name);
}
public class AbstractMethod extends Abs{
    void display(String name){
        System.out.println( "Name : "+name);
    }
    public static void main(String[] args) {
        AbstractMethod obj = new AbstractMethod();
        obj.display("Manoranjan kumar");
    }
    
}
