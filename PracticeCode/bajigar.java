package PracticeCode;
public class bajigar {
    public static void main(String[] args) {
        student s1= new student();
        student s2=new student("Manoranjan kumar");
        
    }
}

class student{
    
    String name;
    int roll;
    int age;
    String college;
    student(){
         this("unkown");
         System.out.println("First constructor");
    }
    student(String n){
        this(n, 0);
        System.out.println("Second constructor");
    }
    student(String n,int r){
        this(n, r, 0);
        System.out.println("Third constructor");
    }
    student(String n ,int r,int age){
        this(n, r, age, "Unknow");
        System.out.println("Fourth constructor");
    }

    student(String n,int r,int a,String c){
        this.name = n;
        this.roll = r;
        this.age = a;
        this.college = c;
        System.out.println("Fifth constructor");
    }
}
