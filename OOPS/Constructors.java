
class Student{
    String name;
    int roll;
    Student(String name, int roll){
        this.name = name;
        this.roll =roll;
    }
}
public class Constructors {
    public static void main(String[] args) {
        Student s = new Student("Manoranjan kumar", 25);
        System.out.println("Name : "+s.name + " \nRoll number  : "+s.roll);
    }
}
