import java.util.*;
class Students {
    public String name;
    public int roll;
    Students(String name,int roll){
        this.name=name;
        this.roll=roll;
    }
    @Override 
    public String toString() {
        return "{Name: " + name + " , Roll Number: " + roll+"}";
    }

}
public class Main{
    public static void main(String args[]){
        var student=new ArrayList<Students>();
        student.add(new Students("Manoranjan kumar", 25));
        student.add(new Students("Munnu kumar", 9));
        student.add(new Students("Raushan kumar", 79));
        System.out.println(student);
        student.sort(null);
        System.out.println(student);
    }
}