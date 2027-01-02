package Multithreading;
import java.util.concurrent.atomic.AtomicInteger;
class Counter{
    //int count = 0;
    AtomicInteger count = new AtomicInteger(0);
    void increment(){
        count.incrementAndGet();
        // count.gaddAndGet(10);
        // count.get();
        // count.getAndIncrement();
    }
}
public class AtomicIntegerClass {
    public static void main(String[] args) {
        Counter count = new Counter();
        Thread t1 = new Thread(() ->{
            for(int i = 1;i <= 1000; i++){
                count.increment();
            }
        });
        Thread t2 = new Thread(() ->{
            for(int i = 1;i <= 1000; i++){
                count.increment();
            }
        });
        t1.start();
        t2.start();
        try{
            Thread.sleep(1000);
        }catch(InterruptedException e){}
        System.out.println("Count : "+count.count);
    }
    
}