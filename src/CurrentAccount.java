public class CurrentAccount extends Account {
    private static final double OVERDRAFT_LIMIT = 1000.0;
    public CurrentAccount(String number, String name, double balance) { super(number, name, balance); }
    @Override public void withdraw(double amount) throws InvalidAmountException, InsufficientFundsException {
        if (amount <= 0) throw new InvalidAmountException("Amount must be greater than zero.");
        if (balance - amount < -OVERDRAFT_LIMIT) throw new InsufficientFundsException("Current account overdraft limit is Rs. 1000.");
        balance -= amount;
    }
    @Override public String getAccountType() { return "CURRENT"; }
}
