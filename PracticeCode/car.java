package PracticeCode;


public class car {
    public static  void main(String[] a){
        carmodel newcCarA =new CarB();
        newcCarA.model();
        newcCarA.price();

        carmodel newcCarB =new CarA();
        newcCarB.model();
        newcCarB.price();


        carmodel newcCarA1 =new CarA();
        newcCarA1.model();
        newcCarA1.price();
    }
}

interface  carmodel{
        public void model();
        public  void price(); 

};
class CarA implements  carmodel{
    
    @Override
    public void model() {
        System.out.println("This is a car.");
        
    }
    @Override
    public void price() {
        System.out.println("Prize =$80000");
        
    }
}
class CarB implements  carmodel{
    
    @Override
    public void model() {
        System.out.println("This is B car.");
        
    }
    @Override
    public void price() {
        System.out.println("Prize =$100000");
        
    }
}