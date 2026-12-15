package test;

import main.Bank;
import main.Customer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.IOException;
import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

public class BankTest {

    @Test
    public void testAddMultipleCustomers() {
        Bank bank = new Bank();

        Customer firstCustomer = bank.addCustomer("Eric");
        Customer secondCustomer = bank.addCustomer("Alex");
        Customer thirdCustomer = bank.addCustomer("Lucas");

        assertEquals(3, bank.getNumberOfCustomers());
        assertSame(firstCustomer, bank.getCustomer(0));
        assertSame(secondCustomer, bank.getCustomer(1));
        assertSame(thirdCustomer, bank.getCustomer(2));
    }

    @Test
    public void testViewBalancesForAllCustomers() {
        Bank bank = new Bank();

        bank.addCustomer("Eric");
        bank.addCustomer("Alex");

        Customer eric = bank.getCustomer(0);
        Customer alex = bank.getCustomer(1);

        eric.createAccount().deposit(50, "Deposit");
        eric.createAccount().deposit(75, "Deposit");
        alex.createAccount().deposit(100, "Deposit");

        assertEquals(50, eric.getAccount(0).getBalance(), 0.01);
        assertEquals(75, eric.getAccount(1).getBalance(), 0.01);
        assertEquals(100, alex.getAccount(0).getBalance(), 0.01);
    }

    @Test
    public void testGetCustomerWithInvalidIndexFails() {
        Bank bank = new Bank();
        try {
            bank.getCustomer(0);
            fail();
        } catch (IndexOutOfBoundsException e) {
            // do nothing, test passes
        }
    }

    @Test
    public void testSaveAndLoadKeepsAccounts(@TempDir Path folder) throws IOException {
        String fileName = folder.resolve("bank.json").toString();
        Bank bank = new Bank();
        Customer eric = bank.addCustomer("Eric");
        eric.createAccount().deposit(50, "Deposit");
        eric.createAccount().closeAccount();
        eric.getAccount(0).setName("Savings");
        bank.save(fileName);

        Customer loaded = Bank.load(fileName).getCustomer(0);

        assertEquals("Eric", loaded.getName());
        assertEquals(50, loaded.getAccount(0).getBalance(), 0.01);
        assertEquals(eric.getAccount(0).getTransactionHistory(), loaded.getAccount(0).getTransactionHistory());
        assertEquals("Savings", loaded.getAccount(0).getName());
        assertTrue(loaded.getAccount(1).getIsClosed());
    }

    @Test
    public void testLoadWithNoSaveFileStartsEmpty(@TempDir Path folder) {
        Bank bank = Bank.load(folder.resolve("missing.json").toString());
        assertEquals(0, bank.getNumberOfCustomers());
    }

    @Test
    public void testCollectFees() {
        Bank bank = new Bank();
        Customer customer = bank.addCustomer("Alex");
        customer.createAccount().deposit(100.0, "Deposit");

        bank.collectFees(customer, 0, 10.0);

        assertEquals(90.0, customer.getAccount(0).getBalance(), 0.01);
        assertTrue(customer.getAccount(0).getTransactionHistory().get(1).endsWith("Fee: 10.0"));
    }

    @Test 
    public void testCollectFeesNonExistingAccount() {
        Bank bank = new Bank();
        Customer customer = bank.addCustomer("Alex");
        customer.createAccount().deposit(100.0, "Deposit");

        try {
            bank.collectFees(customer, 1, 10.0);
            fail("Expected IndexOutOfBoundsException to be thrown");
        } catch (IndexOutOfBoundsException e) {
            // Test passes
        }
    }

    @Test
    public void testAddInterestPayment() {
        Bank bank = new Bank();
        Customer customer = bank.addCustomer("Alex");
        customer.createAccount().deposit(100.0, "Deposit");

        bank.addInterestPayment(customer, 0, 0.05); // 5% interest

        assertEquals(105.0, customer.getAccount(0).getBalance(), 0.01);
        assertTrue(customer.getAccount(0).getTransactionHistory().get(1).endsWith("Interest: 5.0"));
    }

    @Test 
    public void testAddInterestPaymentNonExistingAccount() {
        Bank bank = new Bank();
        Customer customer = bank.addCustomer("Alex");
        customer.createAccount().deposit(100.0, "Deposit");

        try {
            bank.addInterestPayment(customer, 1, 0.05);
            fail("Expected IndexOutOfBoundsException to be thrown");
        } catch (IndexOutOfBoundsException e) {
            // Test passes
        }
    }

    @Test 
    public void testAddNegativeInterestPayment() {
        Bank bank = new Bank();
        Customer customer = bank.addCustomer("Alex");
        customer.createAccount().deposit(100.0, "Deposit");

        try {
            bank.addInterestPayment(customer, 0, -0.05);
            fail("Expected IllegalArgumentException to be thrown");
        } catch (IllegalArgumentException e) {
            // Test passes
        }
    }

    @Test
    public void testAddInterestPaymentToEmptyAccount() {
        Bank bank = new Bank();
        Customer customer = bank.addCustomer("Alex");
        customer.createAccount();

        bank.addInterestPayment(customer, 0, 0.05);

        assertEquals(0, customer.getAccount(0).getBalance(), 0.01);
        assertTrue(customer.getAccount(0).getTransactionHistory().isEmpty());
    }

    @Test
    public void testLoginFindsCustomerWithCorrectPassword() {
        Bank bank = new Bank();
        Customer lucas = bank.addCustomer("Lucas", "password1");
        lucas.createAccount().deposit(50, "Deposit");
        bank.addCustomer("Eric", "password2").createAccount().deposit(100, "Deposit");

        Customer loggedIn = bank.findCustomer("Lucas", "password1");

        assertSame(lucas, loggedIn);
        assertEquals(1, loggedIn.getNumberOfAccounts());
        assertEquals(50, loggedIn.getAccount(0).getBalance(), 0.01);
        assertNull(bank.findCustomer("Lucas", "test"));
    }

    @Test
    public void testAdministratorLogin() {
        Bank bank = new Bank();
        bank.addCustomer("Eric", "password");

        assertTrue(bank.isAdministrator("admin", "admin123"));
        assertFalse(bank.isAdministrator("admin", "wrong"));
        assertFalse(bank.isAdministrator("Eric", "password"));
    }

    @Test 
    public void testAddInterestPaymentToAllAccounts() {
        Bank bank = new Bank();
        Customer customer1 = bank.addCustomer("Alex");
        customer1.createAccount().deposit(100.0, "Deposit");
        customer1.createAccount().deposit(200.0, "Deposit");

        Customer customer2 = bank.addCustomer("Eric");
        customer2.createAccount().deposit(300.0, "Deposit");

        bank.addInterestPaymentToAllAccounts(0.10); // 10% interest

        assertEquals(110.0, customer1.getAccount(0).getBalance(), 0.01);
        assertEquals(220.0, customer1.getAccount(1).getBalance(), 0.01);
        assertEquals(330.0, customer2.getAccount(0).getBalance(), 0.01);
    }

    @Test
    public void testAddInterestToAllAccountsSkipsClosedAccounts() {
        Bank bank = new Bank();
        Customer alex = bank.addCustomer("Alex");
        alex.createAccount().deposit(100.0, "Deposit");
        alex.createAccount().closeAccount();
        Customer eric = bank.addCustomer("Eric");
        eric.createAccount().deposit(200.0, "Deposit");

        bank.addInterestPaymentToAllAccounts(0.10);

        assertEquals(110.0, alex.getAccount(0).getBalance(), 0.01);
        assertTrue(alex.getAccount(1).getIsClosed());
        assertEquals(220.0, eric.getAccount(0).getBalance(), 0.01);
    }
}
