package PracticeCode;
class student{
        private 
            String name;
            int roll;
            double marks;
        student(String n,int r,double m){
            this.name=n;
            this.marks=m;
            this.roll=r;
        }
        void display(){
            System.out.println("********************************");
            System.out.println("Name:"+name);
            System.err.println("Roll no:"+roll);
            System.out.println("Marks:"+marks);
            
            
        }
    }
public class cs {
    
    
    public static void main(String[] args){
        student s1=new student("Manoranjan", 25, 8.85);
        s1.display();
        student s2=new student("Munnu", 29, 9.3);
        s2.display();


    }
    
}
