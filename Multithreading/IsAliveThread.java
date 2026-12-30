package Multithreading;

public class IsAliveThread {
    public static void main(String[] args) {
        Thread t = new Thread(() -> {
            System.out.println("Thread is Creating....");
        });
        System.out.println(t.isAlive());
        t.start();
        System.out.println(t.isAlive());

    }
}
