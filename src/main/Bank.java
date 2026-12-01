package main; 

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Bank {
    private List<Customer> customers; 
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    public Bank() {
        this.customers = new ArrayList<>(); 
    }

    public Customer addCustomer(String name) {
        return addCustomer(name, "");
    }

    public Customer addCustomer(String name, String password) {
        Customer customer = new Customer(name, password); 
        customers.add(customer); 
        return customer; 
    }

    public int getNumberOfCustomers() {
        return customers.size(); 
    }

    public Customer getCustomer(int index) {
        if (index < 0 || index >= customers.size()) {
            throw new IndexOutOfBoundsException("Invalid customer index"); 
        }
        return customers.get(index); 
    }

    public Customer findCustomer(String username, String password) {
        for (int i = 0; i < customers.size(); i++) {
            Customer customer = customers.get(i);
            if (customer.getName().equals(username) && customer.getPassword().equals(password)) {
                return customer;
            }
        }
        return null;
    }

    public void save(String fileName) throws IOException {
        Files.writeString(Path.of(fileName), GSON.toJson(this));
    }

    public static Bank load(String fileName) {
        try {
            return GSON.fromJson(Files.readString(Path.of(fileName)), Bank.class);
        } catch (IOException e) {
            return new Bank();
        }
    }

    public void collectFees(Customer customer, int accountNumber, double amount) {
        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null");
        }
        customer.getAccount(accountNumber).withdraw(amount);
    }

    public void addInterestPayment(Customer customer, int accountNumber, double percentage) {
        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null");
        }
        if (percentage < 0) {
            throw new IllegalArgumentException("Interest percentage cannot be negative");
        }
        BankAccount account = customer.getAccount(accountNumber);
        double interest = account.getBalance() * percentage;
        if (interest > 0) {
            account.deposit(interest);
        }
    }
}