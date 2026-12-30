package Multithreading;
class BankAccount{
    int balance = 10000;
    synchronized void withdrow(int money){
        if(money <= balance){
            System.out.println("Withrow Successful.");
            balance -= money;
            System.out.println("Balance :"+balance);
        }
        else{
            System.out.println("Insufficeint Ballance.");
        }
    }
}
public class SynchronizedThread {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        Thread t1 = new Thread(() ->{
            account.withdrow(5000);
        });
        Thread t2 = new Thread(() ->{
            account.withdrow(3000);
        });
        Thread t3 = new Thread(() ->{
            account.withdrow(5000);
        });
        t1.start();
        t2.start();
        t3.start();
    }
}
