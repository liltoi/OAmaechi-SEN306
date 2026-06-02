public class Main {
    public static void main(String[] args) {
        OverdraftAccount account = new OverdraftAccount(200);

        account.withdraw(150);
        account.withdraw(300);
        account.deposit(100);

        System.out.println("Final balance: " + account.getBalance());
    }
}

