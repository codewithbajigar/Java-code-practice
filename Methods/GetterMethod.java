
public class GetterMethod {
    private String  name;
    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return name;
    }

    public static void main(String[] args) {
        GetterMethod obj = new GetterMethod();  
        obj.setName("Manoranjan kumar");  
        System.out.println("Name : "+ obj.getName());    
    }
}
