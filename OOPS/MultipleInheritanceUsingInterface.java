interface Add{
    int add(int a , int b);
}
interface Sub{
    int sub(int a , int b);
}
class Calculate implements Add ,Sub{
    public int add(int a, int b){
        return  a+b;
    }
    public int sub(int a, int b){
        return  a-b;
    }
}
public class MultipleInheritanceUsingInterface {
    public static void main(String[] args) {
        Calculate calculate = new Calculate();
        System.out.println(calculate.add(10, 30));
        System.out.println(calculate.sub(20,10));
    }
    
}
