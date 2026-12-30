package Multithreading;
class CookingTask extends Thread{
    private String task;
    CookingTask(String task){
        this.task = task;
    }
    public void  run(){
        System.out.println(task +" is being prepare by "+Thread.currentThread().getName());
    }
}
public class ThreadClass {
    public static void main(String[] args){
        Thread t1 = new CookingTask("Rice");
        Thread t2 = new CookingTask("Daal");
        Thread t3 = new CookingTask("Salad");
        Thread t4 = new CookingTask("Vejetable");
        t1.start();
        t2.start();
        t3.start();
        t4.start();
    }
}
