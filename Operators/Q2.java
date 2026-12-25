package Operators;
class Student{
    int roll=20;
    String name="Manoranjan Kumar";
    void display(){
        System.out.println("Name:"+name+" \nRoll Number:"+roll);
    }
}
public class Q2 {
    public static void main(String[] args) {
        Student s=new Student();
        s.display();
        
    }
}
