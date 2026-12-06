import java.util.*;
import java.io.*;
import java.time.LocalDate;
public class Bank{
    private List<Account> acc=new ArrayList<>();
    private int accountCounter=1001;
    private int transactionCounter=1001;
    private final String FILE_NAME="accounts.txt";
    private final String TRANSACTION_FILE_NAME = "transactions.txt";
    public Bank(){
        acc=new ArrayList<>();
        try{
            new File(FILE_NAME).createNewFile();
        }
        catch(IOException e){
            System.out.println("File creation error!");
        }
        loadAccountsFromFile();
        try{
            new File(TRANSACTION_FILE_NAME).createNewFile();
        }
        catch(IOException e){
            System.out.println("Transaction file creation error!");
        }
        loadTransactionsFromFile();
    }
    public void createAccount(Account account){
        acc.add(account);
        try(PrintWriter pw = new PrintWriter(
        new FileWriter(FILE_NAME, true))){
        pw.println("Account Number: " + account.getAccNo());
        pw.println("Name: " + account.getName());
        pw.println("Address: " + account.getAddress());
        pw.println("Phone Number: " + account.getPhoneNo());
        pw.println("Password: " + account.getPasswordForStorage());
        pw.println("Balance: " + account.getBalance());
        pw.println("----------------------------");
        pw.println();
        System.out.println("Account Created Successfully!");
        }
        catch(IOException e){
            System.out.println("Error saving account!");
        }
    }
    public Account findAccount(String accNo){
        for(Account a:acc){
            if(a.getAccNo().equals(accNo))
                return a;
        }
        return null;
    }
    public boolean login(String accNo, String password){
        Account a = findAccount(accNo);

        if(a != null && a.getPasswordForStorage().equals(password)){
            System.out.println("Login Successful!");
            return true;
        }
        else{
            System.out.println("Invalid Account Number or Password!");
            return false;
        }
    }
    public void deposit(String accNo,double amount){
        Account a=findAccount(accNo);
        if(a!=null && amount>0){
            a.deposit(amount);
            String id=generateTransactionId();
            String date=LocalDate.now().toString();
            Transaction t=new Transaction(accNo,id,"Deposit",amount,date,a.getBalance());
            recordTransaction(t);
            saveAllAccounts();
        }else
            System.out.println("Invalid account or amount!");
    }
    public void withdraw(String accNo,double amount){
        Account a=findAccount(accNo);
        if(a!=null &&amount>0 && a.getBalance()>=amount){
            a.withdraw(amount);
            String id=generateTransactionId();
            String date=LocalDate.now().toString();
            Transaction t=new Transaction(accNo,id,"Withdrawal",amount,date,a.getBalance());
            recordTransaction(t);
            saveAllAccounts();
        }else
            System.out.println("Invalid account or insufficient balance!");
    }
    public void checkBalance(String accNo){
        Account a=findAccount(accNo);
        if(a!=null)
            a.checkBalance();
        else
            System.out.println("Account not found!");
    }
    private List<Transaction> trans=new ArrayList<>();
    public void recordTransaction(Transaction t){
        trans.add(t);
        try(PrintWriter pw = new PrintWriter(new FileWriter(TRANSACTION_FILE_NAME, true))){
            pw.println("Account Number: " + t.getAccNo());
            pw.println("Transaction ID: " + t.getId());
            pw.println("Type: " + t.getType());
            pw.println("Amount: " + t.getAmount());
            pw.println("Date: " + t.getDate());
            pw.println("Balance: " + t.getBalance());
            pw.println("----------------------------");
            pw.println();
        }
        catch(IOException e){
            System.out.println("Error saving transaction!");
        }
    }
    public void viewTransaction(){
        for(Transaction t:trans)
            System.out.println(t);
    }
    public List<Transaction> getTransactionHistory(String accNo) {
        List<Transaction> history = new ArrayList<>();
        for(Transaction t : trans) {
            if(t.getAccNo().equals(accNo)) {
                history.add(t);
        }
    }
        return history;
    }
    public String generateTransactionId(){
        String id="T"+String.valueOf(transactionCounter);
        transactionCounter++;
        return id;
    }
    public String generateAccountNumber(){
        String accNo="BIS"+String.valueOf(accountCounter);
        accountCounter++;
        return accNo;
    }
    public void updateName(String accNo,String name){
        Account a=findAccount(accNo);
        if(a!=null){
            a.updateName(name);
            saveAllAccounts();
            System.out.println("Account Details Update Successfully!");
        }else
            System.out.println("Account not found!");
    }
    public void updateAddress(String accNo,String address){
        Account a=findAccount(accNo);
        if(a!=null){
            a.updateAddress(address);
            saveAllAccounts();
            System.out.println("Account Details Update Successfully!");
        }else
            System.out.println("Account not found!");
    }
    public void updatePhoneNumber(String accNo,String phoneNo){
        Account a=findAccount(accNo);
        if(a!=null){
            a.updatePhoneNo(phoneNo);
            saveAllAccounts();
            System.out.println("Account Details Update Successfully!");
        }else
            System.out.println("Account not found!");
    }
    public void transferFunds(String senderAccNo,String receiverAccNo,double amount){
        Account sender=findAccount(senderAccNo);
        Account receiver=findAccount(receiverAccNo);
        if(sender!=null && receiver!=null && !senderAccNo.equals(receiverAccNo)){
            if(amount>0 && sender.getBalance()>=amount){
                sender.withdraw(amount);
                receiver.deposit(amount);
                String id1=generateTransactionId();
                String date1=LocalDate.now().toString();
                Transaction t1=new Transaction(senderAccNo,id1,"Transfer Debit",amount,date1,sender.getBalance());
                recordTransaction(t1);
                String id2=generateTransactionId();
                String date2=LocalDate.now().toString();
                Transaction t2=new Transaction(receiverAccNo,id2,"Transfer Credit",amount,date2,receiver.getBalance());
                recordTransaction(t2);
                saveAllAccounts();
            }
            else
                System.out.println("Invalid amount or Insufficient balance!");
        }
        else
            System.out.println("Account not found!");
    }
    private void loadAccountsFromFile(){
        try(BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))){
            String line;
            while((line = br.readLine()) != null){
                String accNo = line.substring(line.indexOf(":") + 2);
                int number = Integer.parseInt(accNo.substring(3));
                if(number >= accountCounter){
                        accountCounter = number + 1;
                }
                String name = br.readLine().substring(6);
                String address = br.readLine().substring(9);
                String phoneNo = br.readLine().substring(14);
                String password = br.readLine().substring(10);
                double balance = Double.parseDouble(br.readLine().substring(9));
                Account a = new Account(accNo,name,address,phoneNo,password,balance);
                acc.add(a);
                br.readLine();
                br.readLine();
            }
        }
        catch(FileNotFoundException e){
            System.out.println("Accounts file not found.");
        }
        catch(IOException e){
            System.out.println("Error reading accounts file.");
        }
    }
    private void saveAllAccounts(){
        try(PrintWriter pw =new PrintWriter(new FileWriter(FILE_NAME))){
            for(Account a:acc){
                pw.println("Account Number: " + a.getAccNo());
                pw.println("Name: " + a.getName());
                pw.println("Address: " + a.getAddress());
                pw.println("Phone Number: " + a.getPhoneNo());
                pw.println("Password: " + a.getPasswordForStorage());
                pw.println("Balance: " + a.getBalance());
                pw.println("----------------------------");
                pw.println();
            }
        }catch(IOException e){
            System.out.println("Error updating accounts file!");
        }
    }
    private void loadTransactionsFromFile(){
        try(BufferedReader br = new BufferedReader(new FileReader(TRANSACTION_FILE_NAME))){
            String line;
            while((line = br.readLine()) != null){
                if(line.startsWith("Account Number: ")){
                    String accNo = line.substring(16);
                    String id = br.readLine().substring(16);
                    int number = Integer.parseInt(id.substring(1));
                    if(number >= transactionCounter){
                        transactionCounter = number + 1;
                    }
                    String type = br.readLine().substring(6);
                    double amount = Double.parseDouble(br.readLine().substring(8));
                    String date = br.readLine().substring(6);
                    double balance = Double.parseDouble(br.readLine().substring(9));
                    Transaction t = new Transaction(accNo,id,type,amount,date,balance);
                    trans.add(t);
                    br.readLine();
                    br.readLine();
                }
            }
        }
        catch(IOException e){
            System.out.println("Error reading transactions file!");
        }
    }
}