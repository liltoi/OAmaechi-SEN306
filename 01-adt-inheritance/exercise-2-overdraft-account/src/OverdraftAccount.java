public class OverdraftAccount extends BankAccount {
    private static final double OVERDRAFT_LIMIT = -500.0;

    public OverdraftAccount(double openingBalance) {
        super(openingBalance);
    }

    @Override
    public void deposit(double amount) {
        super.deposit(amount);
        log("deposit", amount);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal must be positive");
        }

        double newBalance = balance - amount;
        if (newBalance < OVERDRAFT_LIMIT) {
            throw new IllegalArgumentException("Overdraft limit exceeded");
        }

        balance = newBalance;
        log("withdrawal", amount);
    }

    private void log(String transactionType, double amount) {
        System.out.printf(
                "Logged %s of %.2f. Current balance: %.2f%n",
                transactionType,
                amount,
                balance
        );
    }
}

