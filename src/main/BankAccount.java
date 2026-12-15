package main;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BankAccount {

    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    
    private double balance;
    private boolean isClosed;
    private String name;
    private final List<String> transactionHistory;

    public BankAccount() {
        this.balance = 0; 
        this.isClosed = false;
        this.name = "";
        this.transactionHistory = new ArrayList<>();
    }

    private void requireOpen() {
        if (isClosed) {
            throw new IllegalStateException("Account is closed"); 
        }
    }

    private void recordTransaction(String description) {
        String time = LocalDateTime.now().format(TIME_FORMAT);
        this.transactionHistory.add(time + " " + description);
    }

    public void deposit(double amount, String transactionType) {
        requireOpen();
        if(amount > 0) {
            this.balance += amount;
            recordTransaction(transactionType + ": " + amount);
        } else {
            throw new IllegalArgumentException();
        }
    }

    public void closeAccount() {
        requireOpen(); 
        this.isClosed = true; 
    }

    public double getBalance() {
        requireOpen(); 
        return this.balance;
    }

    public boolean getIsClosed() {
        return this.isClosed; 
    }

    public String getName() {
        if (name == null) {
            return "";
        }
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void withdraw(double amount, String transactionType) {
        requireOpen();
        if(amount > 0 && amount <= this.balance) {
            this.balance -= amount;
            recordTransaction(transactionType + ": " + amount);
        } else {
            throw new IllegalArgumentException();
        }
    }

    public List<String> getTransactionHistory() {
        requireOpen();
        return Collections.unmodifiableList(this.transactionHistory);
    }
    
    public void transfer(BankAccount destination, double amount) {
        requireOpen();
        if (destination.getIsClosed()) {
            throw new IllegalStateException("Account is closed");
        }
        this.withdraw(amount, "Transfer Out");
        destination.deposit(amount, "Transfer In");
    }
}
