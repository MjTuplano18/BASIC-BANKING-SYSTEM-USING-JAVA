package model;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class Transaction {
    private final LocalDateTime timestamp;
    private final String type;
    private final double amount;
    private final double balanceAfterTransaction;

    /**
     * Constructor for a new transaction class
     * @param type the type of transaction - deposit, withdraw
     * @param amount the amount of the transaction
     * @param balanceAfterTransaction the total account balance after this transaction occured.
     */

    public Transaction(String type, double amount, double balanceAfterTransaction){
        this.timestamp = LocalDateTime.now();
        this.type = type;
        this.amount = amount;
        this.balanceAfterTransaction = balanceAfterTransaction;
    }

    //getters
    // we dont need a setters since transaction is immutable, it should never change after transaction
    public LocalDateTime getTimestamp(){
        return timestamp;
    }

    public String getType(){
        return type;
    }

    public double getAmount(){
        return amount;
    }

    public double getBalanceAfterTransaction (){
        return balanceAfterTransaction;
    }

    /**
     * Provides a formated string representation of the transaction for display
     */
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String formattedTimestamp = timestamp.format(formatter);


       return String.format("Timestamp: %s | Type: %-10s | Amount: %-10.2f | Balance: %.2f",
                formattedTimestamp, type, amount, balanceAfterTransaction);
    }
}
