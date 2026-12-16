public class SavingsAccount extends Account {
    private static final double MINIMUM_BALANCE = 500.0;
    public SavingsAccount(String number, String name, double balance) { super(number, name, balance); }
    @Override public void withdraw(double amount) throws InvalidAmountException, InsufficientFundsException {
        if (amount <= 0) throw new InvalidAmountException("Amount must be greater than zero.");
        if (balance - amount < MINIMUM_BALANCE) throw new InsufficientFundsException("Savings account must maintain Rs. 500 minimum balance.");
        balance -= amount;
    }
    @Override public String getAccountType() { return "SAVINGS"; }
}
