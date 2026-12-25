package PracticeCode;
class Parent{
    public   static void main(String[] a){
        C obj=new C();
        obj.get();

    }
}
class P{
    P(){
        System.out.println("Parent class");
    }
    public void get(){
        System.out.println("Parent methods");
    }

}
class C extends P{
    C(){
        super();
        System.out.println("Child class");
    }
    public void get(){
        System.out.println("Child Methods");
        super.get();
    }
}