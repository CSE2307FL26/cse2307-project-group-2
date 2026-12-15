package main;

import java.io.IOException;
import java.util.Scanner;

public class MainMenu {

    private static final int EXIT_SELECTION = 12;
    private static final int MAX_SELECTION = 12;
    private static final String SAVE_FILE = "bank.json";

    private BankAccount userAccount;
    private Bank bank;
    private Customer customer;
    private MenuHelper helper;

    public MainMenu() {
        this.bank = Bank.load(SAVE_FILE);
        if (bank.getNumberOfCustomers() == 0) {
            bank.addCustomer("Customer").createAccount();
        }
        this.customer = bank.getCustomer(0);
        this.userAccount = customer.getAccount(0);
        this.helper = new MenuHelper(new Scanner(System.in));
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
        System.out.println("9. Name this account");
        System.out.println("10. Create a user profile");
        System.out.println("11. Log in (customer or administrator)");
        System.out.println("12. Exit the app");
    }

    public void processInput(int selection) {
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
                nameAccount();
                break;
            case 10:
                createProfile();
                break;
            case 11:
                login();
                break;
        }
    }

    public void performDeposit() {
        userAccount.deposit(helper.readAmount("How much would you like to deposit: "), "Deposit");
        System.out.println("Your new balance is: $" + userAccount.getBalance());
    }

    public void performWithdraw() {
        userAccount.withdraw(helper.readAmount("How much would you like to withdraw: "), "Withdraw");
        System.out.println("Your new balance is: $" + userAccount.getBalance());
    }

    public void viewBalances() {
        helper.viewBalances(customer);
    }

    public void openAccount() {
        userAccount = customer.createAccount();
        System.out.println("Opened account " + customer.getNumberOfAccounts() + ". You are now using it.");
    }

    public void switchAccount() {
        viewBalances();
        int accountNumber = helper.getUserSelection(customer.getNumberOfAccounts());
        userAccount = customer.getAccount(accountNumber - 1);
    }

    public void closeAccount() {
        userAccount.closeAccount();
        System.out.println("Account closed.");
    }

    public void nameAccount() {
        String name = helper.readLine("Enter a name for this account: ");
        userAccount.setName(name);
        System.out.println("Account named " + name + ".");
    }

    public void transferMoney() {
        viewBalances();
        int accountNumber = helper.getUserSelection(customer.getNumberOfAccounts());
        userAccount.transfer(customer.getAccount(accountNumber - 1), helper.readAmount("How much would you like to transfer: "));
    }

    public void viewTransactionHistory() {
        System.out.println("Transaction history:");
        for (String entry : userAccount.getTransactionHistory()) {
            System.out.println(entry);
        }
    }

    public void createProfile() {
        String username = helper.readWord("Enter a username: ");
        for (int i = 0; i < bank.getNumberOfCustomers(); i++) {
            if (bank.getCustomer(i).getName().equals(username)) {
                System.out.println("That username is already taken.");
                return;
            }
        }
        String password = helper.readWord("Enter a password: ");
        customer = bank.addCustomer(username, password);
        userAccount = customer.createAccount();
        System.out.println("Profile created for " + username + ".");
    }

    public void login() {
        String username = helper.readWord("Enter a username: ");
        String password = helper.readWord("Enter a password: ");
        if (bank.isAdministrator(username, password)) {
            System.out.println("Logged in as administrator.");
            new AdminMenu(bank, helper).run();
            return;
        }
        Customer match = bank.findCustomer(username, password);
        if (match == null) {
            System.out.println("Incorrect username or password.");
            return;
        }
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
        while (selection != EXIT_SELECTION) {
            displayOptions();
            selection = helper.getUserSelection(MAX_SELECTION);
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
