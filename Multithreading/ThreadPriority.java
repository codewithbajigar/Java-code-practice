package Multithreading;

public class ThreadPriority {
    public static void main(String[] args) {
        Thread t1 = new Thread(() ->{
            System.out.println("Low pririty");
        });
        Thread t2 = new Thread(() ->{
            System.out.println("High priority");
        });
        Thread t3 = new Thread(() ->{
            System.out.println("Medium priority");
        });
        Thread t4 = new Thread(() ->{
            System.out.println("Create priority");
        });
        t1.setPriority(Thread.MIN_PRIORITY);
        t2.setPriority(Thread.MAX_PRIORITY);
        t3.setPriority(Thread.NORM_PRIORITY);
        t4.setPriority(8);
        t1.start();
        t2.start();
        t3.start();
        t4.start();
    }
}
