import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
public class Transaction implements Comparable<Transaction> {
    public static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private final String id, accountNumber, type, description;
    private final double amount, balanceAfter;
    private final LocalDateTime dateTime;
    public Transaction(String id, String accountNumber, String type, double amount, LocalDateTime dateTime, double balanceAfter, String description) {
        this.id=id; this.accountNumber=accountNumber; this.type=type; this.amount=amount; this.dateTime=dateTime; this.balanceAfter=balanceAfter; this.description=description;
    }
    public String getId(){return id;} public String getAccountNumber(){return accountNumber;} public String getType(){return type;}
    public double getAmount(){return amount;} public LocalDateTime getDateTime(){return dateTime;} public double getBalanceAfter(){return balanceAfter;} public String getDescription(){return description;}
    public String toCsv(){return id+","+accountNumber+","+type+","+amount+","+dateTime.format(FORMAT)+","+balanceAfter+","+description.replace(","," ");}
    @Override public int compareTo(Transaction other){return dateTime.compareTo(other.dateTime);}
    public static String header(){return "transactionId,accountNumber,type,amount,dateTime,balanceAfter,description";}
}
