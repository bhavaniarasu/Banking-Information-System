public class Transaction{
    private String accNo;
    private String id;
    private String type;
    private double amount;
    private String date;
    private double balance;
    public Transaction(String accNo,String id,String type,double amount,String date,double balance){
        this.accNo=accNo;
        this.id=id;
        this.type=type;
        this.amount=amount;
        this.date=date;
        this.balance=balance;
    }
    public String getAccNo(){
        return accNo;
    }
    public String getId(){
        return id;
    }
    public String getType(){
        return type;
    }
    public double getAmount(){
        return amount;
    }
    public String getDate(){
        return date;
    }
    public double getBalance(){
        return balance;
    }
    @Override 
    public String toString(){
        return "Account Number: " + accNo +"\nTransaction ID: "+id+"\nTransaction Type: "+type+"\nAmount: "+amount+"\nDate: "+date+"\nBalance After Transaction: "+balance;
    }
}