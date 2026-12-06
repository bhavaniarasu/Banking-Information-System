public  class Account {
    private String accNo;
    private String name;
    private String address;
    private String phoneNo;
    private String password;
    private double balance;
    public Account(String accNo,String name,String address,String phoneNo,String password,double balance){
        this.accNo=accNo;
        this.name=name;
        this.address=address;
        this.phoneNo=phoneNo;
        this.password=password;
        this.balance=balance;
    }
    public String getAccNo(){
        return accNo;
    }
    public String getName(){
        return name;
    }
    public String getAddress(){
        return address;
    }
    public String getPhoneNo(){
        return phoneNo;
    }
    String getPasswordForStorage(){
        return password;
    }
    public double getBalance(){
        return balance;
    }
    public void deposit(double amount){
        if(amount>0){
            balance +=amount;
            System.out.println("Deposit amount successfully.");
        }
        else{
            System.out.println("Invalid deposit amount.");
        }
    }
    public void withdraw(double amount){
        if(amount>0){
            if(amount<=balance){
                balance -=amount;
                System.out.println("Withdrawal amount successfully.");
            }else    
                System.out.println("Insufficient balance.");
        }
        else{
            System.out.println("Invalid withdraw amount.");
        }
    }
    public void checkBalance(){
        System.out.println("Current Balance: "+balance);
    }
    public void updateName(String name){
        this.name=name;
    }
    public void updateAddress(String address){
        this.address=address;
    }
    public void updatePhoneNo(String phoneNo){
        this.phoneNo=phoneNo;
    }
}