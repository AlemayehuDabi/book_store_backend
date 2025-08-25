package main.java.com.backingsystem.models;

enum TransactionType {
    Deposit,
    Withdraw,
    Transfer
}

public class Transaction {
    private int transactionId;
    private int accountId;
    private TransactionType transactionType;
    private double amount;
    private double timestamp;

Transaction(int transactionId, int accountId, TransactionType transactionType, double amount, double timestamp){
    this.transactionId = transactionId;
    this.accountId = accountId;
    this.transactionType = transactionType;
    this.amount =amount;
    this.timestamp = timestamp;
}



}
