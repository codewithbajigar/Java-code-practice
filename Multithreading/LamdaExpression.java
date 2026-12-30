package Multithreading;

public class LamdaExpression {
    public static  void  main(String[] args){
        Runnable task = () -> {
            System.out.println("Task is Running......");
        };
        Thread t = new Thread(task);
        t.start();
    }
}
