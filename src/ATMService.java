import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class ATMService {
    private final InputHelper input;
    private final FileManager files;
    private final Map<String,Customer> customers = new LinkedHashMap<>();
    private final List<Transaction> transactions = new ArrayList<>();
    private final Set<String> transactionIds = new HashSet<>();
    private final Map<String, Transaction> transactionIndex = new HashMap<>();
    private static final String ADMIN_USER="admin", ADMIN_PASSWORD="admin123";
    private static final DateTimeFormatter ID_FORMAT=DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS");

    public ATMService(Scanner scanner) throws IOException {
        input=new InputHelper(scanner);files=new FileManager();
        for(Customer c:files.loadCustomers())customers.put(c.getAccount().getAccountNumber(),c);
        transactions.addAll(files.loadTransactions());for(Transaction t:transactions){transactionIds.add(t.getId());transactionIndex.put(t.getId(),t);}
    }
    public void run(){boolean active=true;while(active){
        System.out.println("\n===== ATM SIMULATION SYSTEM =====\n1. Customer Login\n2. Admin Login\n0. Exit");
        switch(input.integer("Choose: ")){case 1:customerLogin();break;case 2:adminLogin();break;case 0:save();active=false;System.out.println("Thank you. Goodbye!");break;default:System.out.println("Invalid choice.");}
    }}
    private void customerLogin(){String number=input.text("Account number: ");Customer c=customers.get(number);if(c==null){System.out.println("Account not found.");return;}
        boolean ok=false;for(int i=1;i<=3;i++){if(c.verifyPin(input.text("PIN: "))){ok=true;break;}System.out.println("Wrong PIN. Attempts left: "+(3-i));}
        if(!ok){System.out.println("Maximum attempts reached.");return;}System.out.println("Welcome, "+c.getName()+"!");customerMenu(c);
    }
    private void customerMenu(Customer c){boolean done=false;while(!done){
        System.out.println("\n--- CUSTOMER MENU ---\n1. Balance\n2. Deposit\n3. Withdraw\n4. Transfer\n5. Transaction history\n6. Mini statement\n7. Change PIN\n0. Logout");
        switch(input.integer("Choose: ")){case 1:balance(c);break;case 2:deposit(c);break;case 3:withdraw(c);break;case 4:transfer(c);break;case 5:showHistory(c);break;case 6:miniStatement(c);break;case 7:changePin(c);break;case 0:done=true;break;default:System.out.println("Invalid choice.");}
    }}
    private void balance(Customer c){System.out.printf("Type: %s | Balance: Rs. %.2f%n",c.getAccount().getAccountType(),c.getAccount().getBalance());}
    private void deposit(Customer c){double amount=input.amount("Deposit amount: Rs. ");try{c.getAccount().deposit(amount);record(c,"DEPOSIT",amount,"Cash deposit");save();System.out.println("Deposit successful.");balance(c);}catch(InvalidAmountException|IOException e){System.out.println("Deposit failed: "+e.getMessage());}}
    private void withdraw(Customer c){double amount=input.amount("Withdrawal amount: Rs. ");try{c.getAccount().withdraw(amount);record(c,"WITHDRAWAL",amount,"Cash withdrawal");save();System.out.println("Withdrawal successful.");balance(c);}catch(InvalidAmountException|InsufficientFundsException|IOException e){System.out.println("Withdrawal failed: "+e.getMessage());}}
    private void transfer(Customer sender){String target=input.text("Beneficiary account number: ");Customer receiver=customers.get(target);if(receiver==null||receiver==sender){System.out.println("Invalid beneficiary.");return;}double amount=input.amount("Transfer amount: Rs. ");
        try{sender.getAccount().withdraw(amount);receiver.getAccount().deposit(amount);record(sender,"TRANSFER_OUT",amount,"To "+target);record(receiver,"TRANSFER_IN",amount,"From "+sender.getAccount().getAccountNumber());save();System.out.println("Transfer successful.");}
        catch(InvalidAmountException|InsufficientFundsException|IOException e){System.out.println("Transfer failed: "+e.getMessage());}}
    private void record(Customer c,String type,double amount,String description)throws IOException{String id="TX"+LocalDateTime.now().format(ID_FORMAT);while(transactionIds.contains(id))id+="X";transactionIds.add(id);Transaction t=new Transaction(id,c.getAccount().getAccountNumber(),type,amount,LocalDateTime.now(),c.getAccount().getBalance(),description);transactions.add(t);transactionIndex.put(id,t);files.appendTransaction(t);}
    private List<Transaction> forCustomer(Customer c){String no=c.getAccount().getAccountNumber();return transactions.stream().filter(t->t.getAccountNumber().equals(no)).sorted(Comparator.comparing(Transaction::getDateTime).reversed()).collect(Collectors.toList());}
    private void showHistory(Customer c){printTransactions(forCustomer(c));}
    private void miniStatement(Customer c){Queue<Transaction> recent=new LinkedList<>();for(Transaction t:forCustomer(c)){if(recent.size()==5)break;recent.offer(t);}System.out.println("--- LAST FIVE TRANSACTIONS ---");printTransactions(new ArrayList<>(recent));}
    private void changePin(Customer c){if(!c.verifyPin(input.text("Current PIN: "))){System.out.println("Incorrect PIN.");return;}String pin=input.text("New 4-digit PIN: ");if(!pin.matches("\\d{4}")||!pin.equals(input.text("Confirm PIN: "))){System.out.println("Invalid PIN or confirmation mismatch.");return;}Customer updated=new Customer(c.getCustomerId(),c.getName(),pin,c.getAccount());customers.put(c.getAccount().getAccountNumber(),updated);save();System.out.println("PIN updated.");}
    private void adminLogin(){String u=input.text("Admin username: "),p=input.text("Admin password: ");if(ADMIN_USER.equals(u)&&ADMIN_PASSWORD.equals(p))adminMenu();else System.out.println("Invalid admin login.");}
    private void adminMenu(){boolean done=false;while(!done){System.out.println("\n--- ADMIN MENU ---\n1. View accounts\n2. Add customer\n3. All transactions\n4. Search transaction ID\n5. Summary\n6. Export CSV\n0. Logout");switch(input.integer("Choose: ")){case 1:viewAccounts();break;case 2:addCustomer();break;case 3:allTransactions();break;case 4:searchTransaction();break;case 5:summary();break;case 6:export();break;case 0:done=true;break;default:System.out.println("Invalid choice.");}}}
    private void viewAccounts(){TreeSet<String> sortedNumbers=new TreeSet<>(customers.keySet());for(String number:sortedNumbers){Customer c=customers.get(number);System.out.printf("%s | %s | %s | Rs. %.2f%n",number,c.getName(),c.getAccount().getAccountType(),c.getAccount().getBalance());}}
    private void addCustomer(){String id=input.text("Customer ID: "),name=input.text("Name (no commas): "),no=input.text("Account number: "),pin=input.text("4-digit PIN: ");if(id.isEmpty()||name.isEmpty()||name.contains(",")||no.isEmpty()||!pin.matches("\\d{4}")||customers.containsKey(no)){System.out.println("Invalid or duplicate details.");return;}
        System.out.println("1. Savings  2. Current");int type=input.integer("Account type: ");if(type!=1&&type!=2){System.out.println("Invalid type.");return;}double opening=input.amount("Opening balance: Rs. ");if(opening<0||(type==1&&opening<500)){System.out.println("Invalid opening balance. Savings requires at least Rs. 500.");return;}
        Account a=type==1?new SavingsAccount(no,name,opening):new CurrentAccount(no,name,opening);customers.put(no,new Customer(id,name,pin,a));save();System.out.println("Account created.");}
    private void allTransactions(){List<Transaction> sorted=new ArrayList<>(transactions);sorted.sort(Comparator.reverseOrder());printTransactions(sorted);}
    private void searchTransaction(){String id=input.text("Transaction ID: ");Transaction found=transactionIndex.get(id);if(found!=null)printTransaction(found);else System.out.println("Not found.");}
    private void summary(){double in=transactions.stream().filter(t->t.getType().equals("DEPOSIT")||t.getType().equals("TRANSFER_IN")).mapToDouble(Transaction::getAmount).sum();double out=transactions.stream().filter(t->t.getType().equals("WITHDRAWAL")||t.getType().equals("TRANSFER_OUT")).mapToDouble(Transaction::getAmount).sum();
        PriorityQueue<Transaction> top=new PriorityQueue<>(Comparator.comparingDouble(Transaction::getAmount).reversed());top.addAll(transactions);Set<String> active=new HashSet<>();for(Transaction t:transactions)active.add(t.getAccountNumber());
        System.out.println("Customers: "+customers.size()+" | Accounts with transactions: "+active.size());System.out.printf("Deposits/transfer-in: Rs. %.2f%nWithdrawals/transfer-out: Rs. %.2f%n",in,out);System.out.println("Top 3 transactions:");for(int i=0;i<3&&!top.isEmpty();i++)printTransaction(top.poll());}
    private void export(){try{files.exportTransactions(transactions);System.out.println("Exported to data/transactions_export.csv");}catch(IOException e){System.out.println("Export failed: "+e.getMessage());}}
    private void printTransactions(List<Transaction> list){if(list.isEmpty()){System.out.println("No transactions.");return;}ListIterator<Transaction> it=list.listIterator();while(it.hasNext())printTransaction(it.next());}
    private void printTransaction(Transaction t){StringBuilder line=new StringBuilder();line.append(t.getId()).append(" | ").append(t.getAccountNumber()).append(" | ").append(t.getType()).append(" | Rs. ").append(String.format("%.2f",t.getAmount())).append(" | ").append(t.getDateTime()).append(" | Balance Rs. ").append(String.format("%.2f",t.getBalanceAfter())).append(" | ").append(t.getDescription());System.out.println(line);}
    private void save(){try{files.saveCustomers(customers.values());}catch(IOException e){System.out.println("Could not save customer data: "+e.getMessage());}}
}
