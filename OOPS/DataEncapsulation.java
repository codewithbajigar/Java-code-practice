class Student{
    private String name;
    private int  id;
    public void setName(String name){
        this.name = name;
    }
    public  void setId(int id){
        this.id = id;
    }
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
}
public class DataEncapsulation {
    public static  void main(String[] args){
        Student s1 = new Student();
        s1.setId(1234567);
        s1.setName("Manoranjan kumar");
        System.out.println("Name : "+s1.getName());
        System.out.println("ID : "+s1.getId());
    
    }
}
