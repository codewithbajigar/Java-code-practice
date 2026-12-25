package PracticeCode;
public class BankAccount {
    String name;
    String accountNumber;
    double balance;
    void deposit(double amount) { 
        if (amount > 0) {
            balance += amount;
        }
    }
    void display() {
        System.out.println("Name:"+name+"\nAccount: " + accountNumber + "\nBalance: " + balance );
    }
    public static void main(String[] args) {
        BankAccount acc = new BankAccount();
        acc.name="Manoranjan kumar";
        acc.accountNumber = "SB1001";
        acc.balance = 5000.0;
        acc.deposit(1500.0);
        acc.display();
        }
}

