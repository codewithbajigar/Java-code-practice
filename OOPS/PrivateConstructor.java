class Private{
    private  Private(){
    }
    static void display(){
        System.out.println("Private constructor class");
    }
}
public class PrivateConstructor {
    public static void main(String[] args) {
        Private.display();
    }
    
}
