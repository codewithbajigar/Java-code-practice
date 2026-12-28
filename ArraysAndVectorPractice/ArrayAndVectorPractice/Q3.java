package ArraysAndVectorPractice.ArrayAndVectorPractice;
// constructor
class Students{
    Students(){
        System.out.println("Constructor called.");
    }
    void display(){
        System.out.println("Welcome to java.");
    }
}
public class Q3 {
    public static void main(String[] args) {
        Students s = new Students();
        s.display();
    }
}
