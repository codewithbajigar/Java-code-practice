package Multithreading;
class ShareData{
    int data;
    boolean available = false;
    synchronized void produce(int value) throws InterruptedException{
        while(available){
            wait();
        }
        data = value;
        available = true;
        System.out.println("Produced : "+data);
        notifyAll();
    }

    synchronized void consume() throws InterruptedException{
        while(!available){
            wait();
        }
        System.out.println("Consumed : "+data);
        available = false;
        notifyAll();
    }
}
public class InterThreadCommunication {
    public static void main(String[] args){
        ShareData shareData = new ShareData();
        Thread producer = new Thread(() -> {
            try{
                for(int i = 1; i <= 10 ;i++){
                    shareData.produce(i);
                }
            }
            catch(InterruptedException e){
                System.out.println("Error");
            }
        });
        Thread consumer = new Thread(() -> {
            try{
                for(int i = 1; i <= 10 ;i++){
                    shareData.consume();
                }
            }
            catch(InterruptedException e){
                System.out.println("Error");
            }
        });
        producer.start();
        consumer.start();
    }
}
