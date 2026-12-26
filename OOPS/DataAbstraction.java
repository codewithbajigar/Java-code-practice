abstract class Vehical{
    abstract void start();
}
class Car extends  Vehical{
    void start(){
        System.out.println("This is abstract implementation");
    }
}

public class DataAbstraction {
    public static void main(String[] args) {
        Car car = new Car();
        car.start();
        
    }
}

