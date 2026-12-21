public class BankTest {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount();
        acc.setOwner("Dishant");

        acc.deposit(500);
        System.out.println("Withdraw 200: " + acc.withdraw(200));
        System.out.println("Withdraw 100: " + acc.withdraw(1000));

        System.out.println(acc.getOwner() + " has " + acc.getBalance());
    }
}
