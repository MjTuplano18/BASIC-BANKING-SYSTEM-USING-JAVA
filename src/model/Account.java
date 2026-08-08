package model;
import java.util.ArrayList;
import java.util.List;

public class Account {
    // private fields
    private String accountNumber;
    private String accountName;
    private Double balance;
    private final List<Transaction> transactions;

    public Account(String number, String name){
        this.accountNumber = number;
        this.accountName = name;
        this.balance = 0.0;
        this.transactions = new ArrayList<>();
    }

    public Account(String number, String name, double balance){
        this.accountNumber = number;
        this.accountName = name;
        this.balance = balance;
        this.transactions = new ArrayList<>();
    }

    //public getters to read the data
    public String getAccountNumber(){
        return this.accountNumber;
    }

    public String getAccountName(){
        return this.accountName;

    }
    public Double getBalance(){
        return this.balance;
    }

     public List<Transaction> getTransactions(){
        return transactions;
    }


    //public setters to safely change the data
    public void setAccountNumber(String accountNumber){
        this.accountNumber = accountNumber;

    }

    public void setAccountName(String accountName){
        this.accountName = accountName;
    }

    public void setBalance(Double balance){
        if(balance>= 0) {
            this.balance = balance;

        }



    }

 /**
     * Adds a positive amount to the current balance.
     * @param amount The amount to deposit must be greater than 0
     * @return true if the withdrawal was succesful, false otherwise
     */
    public boolean deposit (double amount){
        if (amount > 0){
            this.balance+= amount;

            // Create a transaction and add it to the list// transaction object memory
            Transaction newTrans = new Transaction(" Deposit :", amount, this.balance);
            this.transactions.add(newTrans);

            return true;

        }
        return false;


    }

    public boolean withdraw(double amount){
        if(amount > 0 && this.balance >= amount){
            this.balance -= amount;

            Transaction newTrans = new Transaction(" Withdraw :", amount, this.balance);
            this.transactions.add(newTrans);
            return true;
        }
        return false;

    }




}

