package labprograms;

public class Account2_1 {
    private static int accCounter = 1001;
    private int accNum;
    private double balance;
    private Person2_1 accHolder;

    public Account2_1(double initialBalance, Person2_1 holder) {
        accNum = accCounter++;
        balance = initialBalance;
        accHolder = holder;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        if (balance - amount >= 500) {
            balance -= amount;
        }
    }

    public double getBalance() {
        return balance;
    }

    public String toString() {
        return "Account Number: " + accNum + ", Balance: " + balance + ", Holder: " + accHolder.getName();
    }
}
