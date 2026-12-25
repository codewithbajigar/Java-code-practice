package PracticeCode;
class Myclass{
    private 
    String name;
    int roll;
    public void student(String name, int roll){
        this.name=name;
        this.roll=roll;
        
        
    }
       Myclass(){
        System.out.println("+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
        System.out.println("College name :Muzaffarpur College of Professional Education");
    }
    public void getstd(){
        System.out.println("Student Name :"+name+" \n"+"Roll number :"+roll);
    }
}
class call{
    public static void main(String[] arg){
        Myclass obj =new Myclass();
        obj.student("Manoranjan kumar ",25 );
        obj.getstd();
        Myclass obj1 =new Myclass();
        obj1.student("Munnu kumar ",29 );
        obj1.getstd();
        System.out.println("+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
    }
}