package day08Bank;

public class Transaction {
    private String id;
    private String type;
    private double balance;
    private double amount;
    private String otherAccount;
    private String time;

    public Transaction(String id, String type, double balance, double amount, String otherAccount,String time) {
        this.id = id;
        this.type = type;
        this.balance = balance;
        this.amount = amount;
        this.otherAccount = otherAccount;
        this.time=time;
    }

    public Transaction(){};

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getOtherAccount() {
        return otherAccount;
    }

    public void setOtherAccount(String otherAccount) {
        this.otherAccount = otherAccount;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }
}
