class Parameterized{
    String name;
    int age;
    Parameterized(String name , int age){
        this.name = name;
        this.age = age;
    }
}
public class ParameterizedConstructors {
    public static void main(String[] args){
        Parameterized obj = new Parameterized("Manoranjan Kumar", 19);
        System.out.println("Name  : "+obj.name + " \nAge  : "+ obj.age);
    }
}
