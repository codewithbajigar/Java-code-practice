package PracticeCode;
abstract  class animal{
    abstract void  speak();
    
}


class cow extends animal{
     void speak(){
        System.out.println("Cow Speaking......");
     }
}

class Dog extends animal{
    void speak(){
        System.out.println("Dog Speaking.....");
    }
}

public class abscla{
    public static void main(String[] args) {
        animal newcow=new cow();
        animal newdog=new Dog();
        newcow.speak();
        newdog.speak();

    }
}