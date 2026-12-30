package Multithreading;

public class SetThreadName {
    public static void main(String[] args) {
        Thread t = new Thread(() ->{
            System.out.println("Thread name :"+Thread.currentThread().getName());
        });
        t.setName("MyThread");
        t.start();
    }
}
