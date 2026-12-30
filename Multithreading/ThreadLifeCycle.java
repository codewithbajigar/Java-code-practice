package Multithreading;

public class ThreadLifeCycle {
    public static void main(String[] args) throws InterruptedException{
        Thread t = new Thread(() ->{
            System.out.println("Thread is running.....");
        });
        System.out.println(t.getState());
        t.start();
        System.out.println(t.getState());
        t.join();
        System.out.println(t.getState());
        
    }
}
