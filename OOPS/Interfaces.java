interface Payment{
    void pay(int amount);
}
class UPIPayment implements  Payment{
    public void pay(int amount){
        System.out.println("Paid "+amount +" Using UPI ");
    }
}
class CardPayment implements  Payment{
    public void pay(int amount){
        System.out.println("Paid "+amount +" Using CARD ");
    }
}
public class Interfaces {
    public static void main(String[] args) {
        Payment pay1 = new UPIPayment();
        pay1.pay(5000);
        Payment pay2 = new CardPayment();
        pay2.pay(10000);
    }
}
