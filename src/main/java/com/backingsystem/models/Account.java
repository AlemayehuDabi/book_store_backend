package main.java.com.backingsystem.models;


public class Account {
    private int accountId;
    private String customerName;
    private double balance;

//    constructor
    Account(int accountId, String customerName, double balance){
        this.accountId = accountId;
        this.customerName =customerName;
        this.balance=balance;
    }

//    get account id
    public int getAccountId () {
        return accountId;
    }

//    get account name
    public String getCustomerName () {
        return customerName;
    }

//    get balance
    public double getBalance () {
        return balance;
    }


//    deposit
    String deposit (double amount) {
        if(amount <= 0){
            return "amount must be positive";
        }

        this.balance += amount;
        return "Successfully deposited " + amount + " to" + customerName + " account";
    }

//    withdraw
    String withdraw (double amount) {
        if(amount <= 0){
            return "amount must be positive";
        }

        if(this.balance < amount){
            return "Insufficient amount";
        }

        this.balance -= amount;
        return "Successfully withdraw " + amount + " from" + customerName + " account." + " current account balance " + balance;
    }

//    transfer
    String transfer (Account otherAccountId,  double amount) {

        if(otherAccountId == null){
            return "other account id should not be null";
        }

        if(amount < 0 ){
            return "amount must be positive";
        }

        if(this.balance < 0) {
            return "Insufficient amount";
        }



        this.balance -= amount;

        otherAccountId.balance += amount;

        return "Successfully transfer " + amount + " to" + otherAccountId;
    }
}
