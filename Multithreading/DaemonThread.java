package Multithreading;

public class DaemonThread {
    public static void main(String[] args) {
            Thread t = new Thread(() ->{
            while (true) {
                System.out.println("Background service running....");
                try{
                    Thread.sleep(1000);
                }
                catch(InterruptedException e){
                    System.out.println("Error");
                }
            }
        });
        t.setDaemon(true);
        t.start();
        System.out.println("Main Thread Comleted.");
    }    

}
