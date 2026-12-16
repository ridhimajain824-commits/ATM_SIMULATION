public class Customer {
    private final String customerId, name, pin;
    private final Account account;
    public Customer(String id, String name, String pin, Account account) {
        this.customerId = id; this.name = name; this.pin = pin; this.account = account;
    }
    public String getCustomerId() { return customerId; }
    public String getName() { return name; }
    public String getPin() { return pin; }
    public Account getAccount() { return account; }
    public boolean verifyPin(String enteredPin) { return pin.equals(enteredPin); }
    public String toCsv() {
        return customerId + "," + name + "," + pin + "," + account.getAccountType() + "," + account.getAccountNumber() + "," + account.getBalance();
    }
}
