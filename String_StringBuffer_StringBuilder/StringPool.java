
public class StringPool {
    public static  void main(String[] args){
        String str1 = "Manoranjan";
        String str2 = "Manoranjan";

        if(str1 == str2){
            System.out.println("Yes");
        }
        else{
            System.out.println("No");
        }
        String s1 = new String("Manoranjan");
        String s2 = new String("Manoranjan");
        if(s1 == s2){
            System.out.println("Yes");
        }
        else{
            System.out.println("No");
        }
    }
}
