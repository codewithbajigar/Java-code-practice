package PracticeCode;
class  data{
    private    
        String name;
        int roll;
        double marks;
    data(String n,int a){
        this.name=n;
        this.roll=a;
    }
    data(String n,int a,double marks){
        this.name=n;
        this.roll=a;
        this.marks=marks;
    }
    public void get(){
        System.out.println("Name: " +name);
        System.out.println("Roll: " +roll);
        System.out.println("Marks: " +marks);
        
    }
};

class  data1 extends data{
    data1(String n,int a){
        super(n,a);
    }
    public void get(){
        super.get();
    }
};
class data2 extends data{
    data2(String n,int a){
        super(n,a);
    }
    public void get(){
        super.get();
    }
};
public class poli {
    public static void main(String[] args) {
        data obj=new data("Manoranjan",18,89.5);
        obj.get();
        data obj1=new data("Manoranjan Kumar",18);
        obj1.get();
        data1 obj2Data1=new data1("Munnu",29);
        obj2Data1.get();
        data2 obj2=new data2("Raushan",79);
        obj2.get();
    }  
}
