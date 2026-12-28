package ArraysAndVectorPractice.ArrayAndVectorPractice;
// Write a program to create a class and displayusing and student details using and object.
class Student {
    int roll=101;
    String name="Mnoranjan kumar";
    void display(){
        System.out.println("Name:"+name);
        System.out.println("Roll number:"+roll);
    }
}
public class Q1 {
    public static void main(String[] args) {
        Student s = new Student();
        s.display();
    }
    
}
