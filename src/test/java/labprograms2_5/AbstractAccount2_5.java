package labprograms2_5;

abstract class Account2_5 {
    protected int accNum;
    protected double balance;
    private static int accCounter = 3001;

    public Account2_5(double balance) {
        this.accNum = accCounter++;
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public abstract boolean withdraw(double amount);

    public double getBalance() {
        return balance;
    }
}

public class AbstractAccount2_5 extends Account2_5 {
    public AbstractAccount2_5(double balance) {
        super(balance);
    }

    public boolean withdraw(double amount) {
        if (balance - amount >= 500) {
            balance -= amount;
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        AbstractAccount2_5 acc = new AbstractAccount2_5(2000);
        acc.deposit(1000);
        acc.withdraw(1800);
        System.out.println("Final Balance: " + acc.getBalance());
    }
}
