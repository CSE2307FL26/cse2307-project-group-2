package test;

import main.AdminMenu;
import main.Bank;
import main.Customer;
import main.MenuHelper;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Scanner;

import org.junit.jupiter.api.Test;

public class AdminMenuTest {

    private Bank makeBank() {
        Bank bank = new Bank();
        bank.addCustomer("Eric").createAccount().deposit(50, "Deposit");
        bank.addCustomer("Alex").createAccount().deposit(100, "Deposit");
        return bank;
    }

    @Test
    public void testCollectFeeFromChosenAccount() {
        Bank bank = makeBank();
        AdminMenu adminMenu = new AdminMenu(bank, new MenuHelper(new Scanner("2 1 10")));

        adminMenu.collectFee();

        assertEquals(90, bank.getCustomer(1).getAccount(0).getBalance(), 0.01);
    }

    @Test
    public void testAddInterestToChosenAccount() {
        Bank bank = makeBank();
        AdminMenu adminMenu = new AdminMenu(bank, new MenuHelper(new Scanner("2 1 10")));

        adminMenu.addInterest();

        assertEquals(110, bank.getCustomer(1).getAccount(0).getBalance(), 0.01);
    }

    @Test
    public void testAddInterestToEveryOpenAccount() {
        Bank bank = makeBank();
        Customer eric = bank.getCustomer(0);
        eric.createAccount().closeAccount();
        AdminMenu adminMenu = new AdminMenu(bank, new MenuHelper(new Scanner("10")));

        adminMenu.addInterestToAll();

        assertEquals(55, eric.getAccount(0).getBalance(), 0.01);
        assertTrue(eric.getAccount(1).getIsClosed());
        assertEquals(110, bank.getCustomer(1).getAccount(0).getBalance(), 0.01);
    }

    @Test
    public void testFeeLargerThanBalanceIsRejectedAndAdminLogsOut() {
        Bank bank = makeBank();
        AdminMenu adminMenu = new AdminMenu(bank, new MenuHelper(new Scanner("2 2 1 500 5")));

        adminMenu.run();

        assertEquals(100, bank.getCustomer(1).getAccount(0).getBalance(), 0.01);
    }
}
