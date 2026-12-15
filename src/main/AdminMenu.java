package main;

public class AdminMenu {

    private static final int LOG_OUT_SELECTION = 5;

    private Bank bank;
    private MenuHelper helper;

    public AdminMenu(Bank bank, MenuHelper helper) {
        this.bank = bank;
        this.helper = helper;
    }

    public void displayOptions() {
        System.out.println("Administrator menu");
        System.out.println("1. View all customers and balances");
        System.out.println("2. Collect a fee from an account");
        System.out.println("3. Add interest to an account");
        System.out.println("4. Add interest to every open account");
        System.out.println("5. Log out");
    }

    public void processInput(int selection) {
        switch (selection) {
            case 1:
                viewAllCustomers();
                break;
            case 2:
                collectFee();
                break;
            case 3:
                addInterest();
                break;
            case 4:
                addInterestToAll();
                break;
        }
    }

    public void viewAllCustomers() {
        for (int i = 0; i < bank.getNumberOfCustomers(); i++) {
            Customer owner = bank.getCustomer(i);
            System.out.println(owner.getName() + ":");
            helper.viewBalances(owner);
        }
    }

    public Customer chooseCustomer() {
        for (int i = 0; i < bank.getNumberOfCustomers(); i++) {
            System.out.println("Customer " + (i + 1) + ": " + bank.getCustomer(i).getName());
        }
        return bank.getCustomer(helper.getUserSelection(bank.getNumberOfCustomers()) - 1);
    }

    public void collectFee() {
        Customer owner = chooseCustomer();
        helper.viewBalances(owner);
        int accountNumber = helper.getUserSelection(owner.getNumberOfAccounts());
        bank.collectFees(owner, accountNumber - 1, helper.readAmount("How much is the fee: "));
    }

    public void addInterest() {
        Customer owner = chooseCustomer();
        helper.viewBalances(owner);
        int accountNumber = helper.getUserSelection(owner.getNumberOfAccounts());
        bank.addInterestPayment(owner, accountNumber - 1, helper.readAmount("Interest rate in percent: ") / 100);
    }

    public void addInterestToAll() {
        bank.addInterestPaymentToAllAccounts(helper.readAmount("Interest rate in percent: ") / 100);
        System.out.println("Interest added to every open account.");
    }

    public void run() {
        int selection = -1;
        while (selection != LOG_OUT_SELECTION) {
            displayOptions();
            selection = helper.getUserSelection(LOG_OUT_SELECTION);
            try {
                processInput(selection);
            } catch (IllegalStateException e) {
                System.out.println("This account is closed.");
            } catch (IllegalArgumentException e) {
                System.out.println("That account doesn't have enough money.");
            }
        }
        System.out.println("Logged out of the administrator menu.");
    }
}
