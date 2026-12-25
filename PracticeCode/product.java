package PracticeCode;
import java.util.*;
class products{
        String name;
        double price;
        products(String n, double p){ 
            name = n; price = p; 
        }
        public String toString() { 
            return name + ":" + price; 
        }
    }
    public class product {
        public static void main(String[] args) {
            List<products> list = new ArrayList<>();
            list.add(new products("Laptop", 55000));
            list.add(new products("Mouse", 500));
            list.add(new products("Keyboard", 1200));
            list.sort((a, b) -> Double.compare(a.price, b.price));
            System.out.println(list);
        }
}
    

