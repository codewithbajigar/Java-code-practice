package Multithreading;

public class GetThreadName {
    public static void main(String[] args) {
        System.out.println("Thread name :"+Thread.currentThread().getName());
        Thread t = new Thread(() -> {
            System.out.println("Thread name :"+Thread.currentThread().getName());
        });
        t.start();
    }
}
