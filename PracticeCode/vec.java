package PracticeCode;
import java.util.Vector;
public class vec {

    public static void main(String[] args) {
        Vector<String> books = new Vector<>();
        books.add("Java Basics");
        books.add("Data Structures");
        books.add("Networks");
        System.out.println("Vector:"+books);
        System.out.println("Size: " + books.size());
        System.out.println("First: " + books.get(0));
        books.remove(1);
        System.out.println("After removal: " + books);
    }
}