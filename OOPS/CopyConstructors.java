class Copy{
    String name;
    Copy(String name){
        this.name = name;
    }
    Copy(Copy objCopy){
        this.name = objCopy.name;
    }
}
public class CopyConstructors {
    public static void main(String[] args) {
        Copy obj1 = new Copy("Manoranjan kumar");
        Copy obj2 = new Copy(obj1);
        System.out.println("Obj1 Name : "+obj1.name);
        System.out.println("Obj2 Name : "+obj2.name);
    }
    
}
