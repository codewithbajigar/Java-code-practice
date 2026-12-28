
public class ThrowKeyword {
    static  void checkAge(int age){
        if(age < 18) {
            throw new IllegalArgumentException("Age must bu 18 or above.");
        }
    }
    public static void main(String[] args) {
        try{
            checkAge(10);
        }
        catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }
}
