package PracticeCode;
public class TheThreads {
    public static void main(String[] a){
        T newT=new T();
        T1 newT1=new T1();
        newT.start();
        newT1.start();
    }
}
class T extends Thread{
    @Override
    public void run(){
        for(int i=1;i<=10;i++){
            System.out.println("T: " + i);
        }
    }
}
class T1 extends Thread{
    @Override
    public void run(){
        for(int i=1;i<=10;i++){
            System.out.println("T1: " + i);
        }
    }

}
