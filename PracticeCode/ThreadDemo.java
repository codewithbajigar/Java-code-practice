class NewThread1 extends  Thread{
    public void  run(){
        // for(r̥int i=0;i<=10;i++){
            System.out.print("Thread1:"+1+" ");
        // }
        // System.out.println();
    }
}
class NewThread2 extends  Thread{
    public void  run(){
        // for(int i=0;i<=10;i++){
            System.out.print("Thread2:"+1+" ");
        // }
    }
}
public class ThreadDemo {
    public static void main(String[] args) {
        var t1=new NewThread1();
        var t2=new NewThread2();
        t1.start();
        t2.start();
    }
}
