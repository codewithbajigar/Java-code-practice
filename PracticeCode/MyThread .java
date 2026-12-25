package demo;
class MyThread extends Thread {
    public void run() {
        System.out.println(getPriority());
    }

    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();
        MyThread t3 = new MyThread();

        t1.setPriority(1);
        t2.setPriority(10);
        t3.setPriority(5);
        t1.start();
        t2.start();
        t3.start();
    }
}