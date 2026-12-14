import java.io.*;
import java.time.LocalDateTime;
import java.util.*;
public class FileManager {
    private final File folder = new File("data");
    private final File customersFile = new File(folder,"customers.csv");
    private final File transactionsFile = new File(folder,"transactions.csv");
    public FileManager() throws IOException {
        if(!folder.exists() && !folder.mkdirs()) throw new IOException("Could not create data folder.");
        if(!customersFile.exists()) try(BufferedWriter w=new BufferedWriter(new FileWriter(customersFile))){
            w.write("customerId,name,pin,accountType,accountNumber,balance\n");
            w.write("C101,Aarav,1234,SAVINGS,1001001,8000.0\nC102,Meera,2345,CURRENT,1001002,15000.0\n");
        }
        if(!transactionsFile.exists()) try(BufferedWriter w=new BufferedWriter(new FileWriter(transactionsFile))){w.write(Transaction.header()+"\n");}
    }
    public List<Customer> loadCustomers() throws IOException {
        List<Customer> list=new ArrayList<>();
        try(BufferedReader r=new BufferedReader(new FileReader(customersFile))){String line;r.readLine();while((line=r.readLine())!=null){
            if(line.trim().isEmpty())continue;String[] p=line.split(",",-1);if(p.length!=6)continue;
            double balance=Double.parseDouble(p[5]);Account a;
            if(p[3].equalsIgnoreCase("SAVINGS"))a=new SavingsAccount(p[4],p[1],balance);
            else if(p[3].equalsIgnoreCase("CURRENT"))a=new CurrentAccount(p[4],p[1],balance);else continue;
            list.add(new Customer(p[0],p[1],p[2],a));
        }}catch(NumberFormatException e){throw new IOException("Invalid balance in customers.csv",e);}return list;
    }
    public List<Transaction> loadTransactions() throws IOException {
        List<Transaction> list=new ArrayList<>();
        try(BufferedReader r=new BufferedReader(new FileReader(transactionsFile))){String line;r.readLine();while((line=r.readLine())!=null){
            if(line.trim().isEmpty())continue;String[] p=line.split(",",-1);if(p.length<7)continue;
            try{list.add(new Transaction(p[0],p[1],p[2],Double.parseDouble(p[3]),LocalDateTime.parse(p[4],Transaction.FORMAT),Double.parseDouble(p[5]),p[6]));}
            catch(RuntimeException e){System.out.println("Skipping an invalid transaction row.");}
        }}return list;
    }
    public void saveCustomers(Collection<Customer> customers) throws IOException {
        try(BufferedWriter w=new BufferedWriter(new FileWriter(customersFile))){w.write("customerId,name,pin,accountType,accountNumber,balance\n");for(Customer c:customers){w.write(c.toCsv());w.newLine();}}
    }
    public void appendTransaction(Transaction t) throws IOException {try(BufferedWriter w=new BufferedWriter(new FileWriter(transactionsFile,true))){w.write(t.toCsv());w.newLine();}}
    public void exportTransactions(List<Transaction> list) throws IOException {try(BufferedWriter w=new BufferedWriter(new FileWriter(new File(folder,"transactions_export.csv")))){w.write(Transaction.header());w.newLine();for(Transaction t:list){w.write(t.toCsv());w.newLine();}}}
}
