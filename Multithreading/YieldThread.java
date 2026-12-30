package Multithreading;
class MyThread extends Thread{
    public void run(){
        for(int i = 1 ; i <= 20;i++){
            System.out.println("Thread Name : "+Thread.currentThread().getName()+" -> Score :"+i);
            Thread.yield();
        }
    }
}
public class YieldThread {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();
        t1.start();
        t2.start();
    }
}
