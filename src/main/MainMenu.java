package main;

import java.io.IOException;
import java.util.Scanner;

public class MainMenu {

    private static final int EXIT_SELECTION = 15;
	private static final int MAX_SELECTION = 15;
    private static final String SAVE_FILE = "bank.json";

	private BankAccount userAccount;
    private Bank bank; 
    private Customer customer;
    private Scanner keyboardInput;
    private boolean isAdministrator;

    public MainMenu() {
        this.bank = Bank.load(SAVE_FILE);
        if (bank.getNumberOfCustomers() == 0) {
            bank.addCustomer("Customer").createAccount();
        }
        this.customer = bank.getCustomer(0);
        this.userAccount = customer.getAccount(0);
        this.keyboardInput = new Scanner(System.in);
    }

    public void displayOptions() {
        System.out.println("Welcome to the 237 Bank App!");
        
        System.out.println("1. Make a deposit");
        System.out.println("2. View transaction history");
        System.out.println("3. Make a withdrawal");
        System.out.println("4. Check account balances");
        System.out.println("5. Open an additional account");
        System.out.println("6. Switch accounts");
        System.out.println("7. Close this account");
        System.out.println("8. Transfer to another account");
        System.out.println("9. View all customers and balances (administrator)"); 
        System.out.println("10. Collect a fee from an account (administrator)");
        System.out.println("11. Add interest to an account (administrator)");
        System.out.println("12. Create a user profile");
        System.out.println("13. Log in");
        System.out.println("14. Name this account");
        System.out.println("15. Exit the app");

    }

    public int getUserSelection(int max) {
        int selection = -1;
        while(selection < 1 || selection > max) {
            System.out.print("Please make a selection: ");
            if (keyboardInput.hasNextInt()) {
                selection = keyboardInput.nextInt();
            } else {
                keyboardInput.next();
            }
        }
        return selection;
    }

    public void processInput(int selection) {
        if (selection >= 9 && selection <= 11 && !isAdministrator) {
            System.out.println("Only an administrator can do this. Log in as the administrator first.");
            return;
        }
        switch (selection) {
            case 1:
                performDeposit();
                break;
            case 2:
                viewTransactionHistory();
                break;
            case 3:
                performWithdraw();
                break;
            case 4:
                viewBalances();
                break;
            case 5:
                openAccount();
                break;
            case 6:
                switchAccount();
                break;
            case 7:
                closeAccount();
                break;
            case 8:
                transferMoney();
                break;
            case 9: 
                viewAllCustomers(); 
                break; 
            case 10:
                collectFee();
                break;
            case 11:
                addInterest();
                break;
            case 12:
                createProfile();
                break;
            case 13:
                login();
                break;
            case 14:
                nameAccount();
                break;
        }
    }

    public double readAmount(String prompt) {
        double amount = -1;
        while(amount <= 0) {
            System.out.print(prompt);
            if (keyboardInput.hasNextDouble()) {
                amount = keyboardInput.nextDouble();
            } else {
                keyboardInput.next();
            }
        }
        return amount;
    }

    public void performDeposit() {
        userAccount.deposit(readAmount("How much would you like to deposit: "), "Deposit");
        System.out.println("Your new balance is: $" + userAccount.getBalance());
    }

    public void performWithdraw() {
        userAccount.withdraw(readAmount("How much would you like to withdraw: "), "Withdraw");
        System.out.println("Your new balance is: $" + userAccount.getBalance());
    }

    public void viewBalances() {
        viewBalances(customer); 
    }

    public void viewBalances(Customer owner) {
        for (int i = 0; i < owner.getNumberOfAccounts(); i++) {
            BankAccount account = owner.getAccount(i);
            String label = "Account " + (i + 1);
            if (!account.getName().isEmpty()) {
                label = label + " (" + account.getName() + ")";
            }
            if (account.getIsClosed()) {
                System.out.println(label + ": closed");
            } else {
                System.out.println(label + ": $" + account.getBalance());
            }
        }
    }

    public void viewAllCustomers() {
        for (int i = 0; i < bank.getNumberOfCustomers(); i++) {
            Customer owner = bank.getCustomer(i); 
            System.out.println(owner.getName() + ":"); 
            viewBalances(owner);
        }
    }

    public Customer chooseCustomer() {
        for (int i = 0; i < bank.getNumberOfCustomers(); i++) {
            System.out.println("Customer " + (i + 1) + ": " + bank.getCustomer(i).getName());
        }
        return bank.getCustomer(getUserSelection(bank.getNumberOfCustomers()) - 1);
    }

    public void collectFee() {
        Customer owner = chooseCustomer();
        viewBalances(owner);
        int accountNumber = getUserSelection(owner.getNumberOfAccounts());
        bank.collectFees(owner, accountNumber - 1, readAmount("How much is the fee: "));
    }

    public void addInterest() {
        Customer owner = chooseCustomer();
        viewBalances(owner);
        int accountNumber = getUserSelection(owner.getNumberOfAccounts());
        bank.addInterestPayment(owner, accountNumber - 1, readAmount("Interest rate in percent: ") / 100);
    }

    public void openAccount() {
        userAccount = customer.createAccount();
        System.out.println("Opened account " + customer.getNumberOfAccounts() + ". You are now using it.");
    }

    public void switchAccount() {
        viewBalances();
        int accountNumber = getUserSelection(customer.getNumberOfAccounts());
        userAccount = customer.getAccount(accountNumber - 1);
    }

    public void closeAccount() {
        userAccount.closeAccount();
        System.out.println("Account closed.");
    }

    public void nameAccount() {
        System.out.print("Enter a name for this account: ");
        keyboardInput.nextLine();
        String name = keyboardInput.nextLine().trim();
        userAccount.setName(name);
        System.out.println("Account named " + name + ".");
    }

    public void transferMoney() {
        viewBalances();
        int accountNumber = getUserSelection(customer.getNumberOfAccounts());
        userAccount.transfer(customer.getAccount(accountNumber - 1), readAmount("How much would you like to transfer: "));
    }

    public void viewTransactionHistory() {
        System.out.println("Transaction history:");
        for (String entry : userAccount.getTransactionHistory()) {
            System.out.println(entry);
        }
    }

    public void createProfile() {
        System.out.print("Enter a username: ");
        String username = keyboardInput.next();
        for (int i = 0; i < bank.getNumberOfCustomers(); i++) {
            if (bank.getCustomer(i).getName().equals(username)) {
                System.out.println("That username is already taken.");
                return;
            }
        }
        System.out.print("Enter a password: ");
        String password = keyboardInput.next();
        isAdministrator = false;
        customer = bank.addCustomer(username, password);
        userAccount = customer.createAccount();
        System.out.println("Profile created for " + username + ".");
    }

    public void login() {
        System.out.print("Enter a username: ");
        String username = keyboardInput.next();
        System.out.print("Enter a password: ");
        String password = keyboardInput.next();
        if (bank.isAdministrator(username, password)) {
            isAdministrator = true;
            System.out.println("Logged in as administrator.");
            return;
        }
        Customer match = bank.findCustomer(username, password);
        if (match == null) {
            System.out.println("Incorrect username or password.");
            return;
        }
        isAdministrator = false;
        customer = match;
        userAccount = customer.getAccount(0);
        System.out.println("Logged in as " + username + ".");
        System.out.println("Your accounts:");
        viewBalances();
    }

    public void saveBank() {
        try {
            bank.save(SAVE_FILE);
        } catch (IOException e) {
            System.out.println("Could not save your accounts.");
        }
    }

    public void run() {
        int selection = -1;
        while(selection != EXIT_SELECTION) {
            displayOptions();
            selection = getUserSelection(MAX_SELECTION);
            try {
                processInput(selection);
            } catch (IllegalStateException e) {
                System.out.println("This account is closed.");
            } catch (IllegalArgumentException e) {
                System.out.println("You don't have enough money in this account.");
            }
            saveBank(); 
        }
    }

    public static void main(String[] args) {
        MainMenu bankApp = new MainMenu();
        bankApp.run();
    }

}
