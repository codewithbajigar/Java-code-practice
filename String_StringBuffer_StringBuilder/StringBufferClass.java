
public class StringBufferClass {
    public static void main(String[] args){
        StringBuffer str = new StringBuffer();
        str.append("Hello ");
        str.append("Manoranjan !");
        String name = str.toString();
        System.out.println(name);
        System.out.println(str.length());
        System.out.println(str.capacity());
        System.out.println(str.substring(6));
        System.out.println(str.reverse());
    }
}
