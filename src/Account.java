public abstract class Account {
    private final String accountNumber;
    private final String ownerName;
    protected double balance;
    public Account(String accountNumber, String ownerName, double balance) {
        this.accountNumber = accountNumber; this.ownerName = ownerName; this.balance = balance;
    }
    public String getAccountNumber() { return accountNumber; }
    public String getOwnerName() { return ownerName; }
    public double getBalance() { return balance; }
    public void deposit(double amount) throws InvalidAmountException {
        if (amount <= 0) throw new InvalidAmountException("Amount must be greater than zero.");
        balance += amount;
    }
    public abstract void withdraw(double amount) throws InvalidAmountException, InsufficientFundsException;
    public abstract String getAccountType();
}
// this method displays the account balance
