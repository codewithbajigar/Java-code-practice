
public class FinalyBlock {
    public static void main(String[] args){
        int[] arr = {10,20,39,40};
        try{
            System.out.println(arr[5]);
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Exception Catch");
        }
        finally{
            System.out.println("Finaly bllock execute.");
        }
    }
}
