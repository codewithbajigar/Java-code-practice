class Counter {
    static int totalCreated = 0;
    Counter() {
        totalCreated++;
    }
    static void showTotal() {
        System.out.println("Objects created: " + totalCreated);
        totalCreated++;
    }
}
/**
 * DemoCons
 */
public class DemoCons {
    public static void main(String[] args) {
        Counter counter=new Counter();
        counter.showTotal();
        counter.showTotal();
        counter.showTotal();
        Counter counter1=new Counter();
        counter1.showTotal();
        Counter counter2=new Counter();
        counter2.showTotal();
        Counter counter3=new Counter();
        counter3.showTotal();

    }
    
}