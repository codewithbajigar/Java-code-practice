abstract class Vehicle{
    abstract void start();
    void stop(){
        System.out.println("Vehicle Stopped");
    }
}
class Car extends Vehicle{
    void start(){
        System.out.println("Car is stared.");
    }
}
public class AbstractClass  {
    public static void main(String[]  args){
        Car car =new Car();
        car.start();
        car.stop();
    }
}
