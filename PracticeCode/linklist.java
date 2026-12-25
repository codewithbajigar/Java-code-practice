package PracticeCode;
import java.util.LinkedList;
public class linklist {

    public static void main(String[] args) {
    LinkedList<String> list = new LinkedList<>();
    list.add("Java");
    list.add("Python");
    list.add("C++");
    System.out.println("List: " + list);
    list.addFirst("HTML");
    list.remove("Python");
    System.out.println("List: " + list);
    System.out.println("First: " + list.getFirst());
    }
}

