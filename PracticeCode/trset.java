package PracticeCode;
import java.util.TreeSet;
public class trset{
 public static void main(String[] args) {
    TreeSet<String> set = new TreeSet<>();
    for(int i=1;i<10;i++){
        set.add(i+".Hello bajigar \n");
        // set.clear();
    }
    // set.add(50);
    // set.add(20);
    // set.add(80);
    // set.add(20);
    // set.add(10);
    System.out.println("Sorted unique: " + (set));
    }
} 
