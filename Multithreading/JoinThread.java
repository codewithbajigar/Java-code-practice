package Multithreading;
class Counting extends  Thread{
    public void run(){
        System.out.println("Counting Starts...");
        for(int i = 1;i <= 100;i++){
            System.out.println("Count :"+i);
        }
        System.out.println("counting Completed..");
    }
}
public class JoinThread {
    public static void main(String[] args) {
        Counting counting = new Counting();
        counting.start();
        try{
            counting.join();
        }
        catch(Exception e){
            System.out.println("Error !");
        }
        System.out.println("Generate report.....");
    }
}
