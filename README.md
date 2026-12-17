# ATM Simulation System - Core Java Console Project

## Selected configuration
- File storage using CSV (no JDBC/MySQL)
- Savings Account and Current Account
- Customer and Admin roles
- No multithreading
- Console-based interface

## Run the project (JDK 8+)
Run these commands from the `ATM_Simulation_Java` project folder:

macOS/Linux:
```bash
javac -d out src/*.java
java -cp out Main
```

Windows PowerShell:
```powershell
javac -d out src\*.java
java -cp out Main
```

## Demo logins
Customer 1: account `1001001`, PIN `1234` (Aarav, Savings, Rs. 8000)
Customer 2: account `1001002`, PIN `2345` (Meera, Current, Rs. 15000)

Admin: username `admin`, password `admin123`

## Customer features
- PIN login with maximum 3 attempts
- Balance inquiry, deposit and withdrawal
- Transfer to another account
- Transaction history and last-five mini statement
- Change PIN

## Admin features
- View accounts in account-number order
- Add customer account
- View all transactions
- Search transaction by ID
- Transaction summary and top 3 transactions
- Export transactions to CSV

## Account rules used for this educational project
- Savings account must retain at least Rs. 500 after withdrawal.
- Current account can use an illustrative overdraft limit of Rs. 1000.
- Amounts must be positive.

## Syllabus mapping through CE-4
| Topic | Where demonstrated |
|---|---|
| Classes, objects, methods, constructors | All model and service classes |
| Encapsulation and `this` | Private fields and constructors |
| Inheritance | SavingsAccount and CurrentAccount extend Account |
| Polymorphism | Account references invoke overridden withdraw methods |
| Abstraction | Abstract Account class |
| Strings and wrapper classes | String validation, Integer.parseInt and Double.parseDouble |
| Exceptions | Custom checked exceptions, NumberFormatException, IOException, try/catch/finally and try-with-resources |
| Collections | ArrayList, LinkedList/Queue, LinkedHashMap, HashMap, HashSet, TreeSet, Deque, PriorityQueue |
| Iterator/ListIterator | Transaction list traversal |
| Comparable/Comparator | Transaction natural ordering and custom Comparator sorting |
| Lambda and Streams | Filtering, totals, sorting and transaction search |
| Generics | Collection types such as List<Customer>, Map<String,Customer>, Optional<Transaction> |
| File handling | FileReader, BufferedReader, FileWriter, BufferedWriter |
| CSV read/write | Customer and transaction persistence and export |
| Validation/testing | PIN, account, menu and amount validation |

## Intentionally omitted because of your preferences
- JDBC, SQL, PreparedStatement and database CRUD: your selected storage is files.
- Threads, synchronization, wait/notify and concurrency: you selected no multithreading.

Some syllabus items are not forced into this core application (for example StringBuffer, LinkedHashSet, StreamTokenizer, and the full JDBC module). StringBuilder is used when formatting transaction output. If your instructor requires every named API to appear in code, we can add a separate small demonstration module without making the ATM logic harder to understand.

## Important security note
This is a classroom demonstration, not production banking software. Demo PINs are stored as plain text in `data/customers.csv`, and admin credentials are hardcoded in `ATMService.java`. Never use real banking credentials or personal account details. Production systems require secure password hashing, robust authorization, audit logs and transaction-safe storage.

## Data files
The application creates `data/customers.csv` and `data/transactions.csv` on first run. Keep the `data` folder beside `src` and run the program from the project root. Back up the `data` folder before deleting or replacing project files.
## today is eval
## this is a comment