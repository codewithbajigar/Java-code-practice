package Multithreading;

public class SleepThread {
    public static void main(String[] args) {
        Thread t = new Thread(() ->{
            System.out.println("Thread Started....");
            for(int i =10; i>=1 ; i--){
                try{
                    Thread.sleep(1000);
                }
                catch(InterruptedException e) {
                    System.out.println("Error !");
                }
                System.out.println("\t "+i);
            }
            System.out.println("Thread Stoped...");
        });
        t.start();
    }
}
