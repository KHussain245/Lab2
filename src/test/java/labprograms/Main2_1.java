package labprograms;

public class Main2_1 {
    public static void main(String[] args) {
        Person2_1 p1 = new Person2_1();
        p1.setName("Khaja Hussain");
        p1.setAge(22);

        Person2_1 p2 = new Person2_1();
        p2.setName("Jai Vardhan");
        p2.setAge(25);

        Account2_1 acc1 = new Account2_1(2000, p1);
        Account2_1 acc2 = new Account2_1(3000, p2);

        acc1.deposit(2000);
        acc2.withdraw(2000);

        System.out.println(acc1.toString());
        System.out.println(acc2.toString());
    }
}
