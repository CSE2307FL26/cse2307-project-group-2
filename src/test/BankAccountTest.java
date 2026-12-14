package test;

import main.BankAccount;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue; 
import static org.junit.jupiter.api.Assertions.assertFalse; 
import static org.junit.jupiter.api.Assertions.fail;

import java.util.List;

import org.junit.jupiter.api.Test;

public class BankAccountTest {

    @Test
    public void testDeposit() {
        BankAccount testAccount = new BankAccount();
        testAccount.deposit(50, "Deposit");
        assertEquals(50, testAccount.getBalance(), 0.01);
    }

    @Test
    public void testInvalidDeposit() {
        BankAccount testAccount = new BankAccount();
        try {
            testAccount.deposit(-50, "Deposit");
            fail();
        } catch (IllegalArgumentException e) {
            //do nothing, test passes
        }
    }

    @Test 
    public void testClosingAccount() {
        BankAccount testAccount = new BankAccount(); 
        testAccount.closeAccount(); 
        assertTrue(testAccount.getIsClosed()); 
    }

    @Test 
    public void testCheckBalanceOfClosedAccountFails() {
        BankAccount testAccount = new BankAccount(); 
        testAccount.closeAccount(); 
        try {
            testAccount.getBalance(); 
            fail(); 
        } catch (IllegalStateException e) {
            // do nothing, test passes
        }
    }

    @Test 
    public void testDepositIntoClosedAccountFails() {
        BankAccount testAccount = new BankAccount(); 
        testAccount.closeAccount(); 
        try {
            testAccount.deposit(50, "Deposit");
            fail(); 
        } catch (IllegalStateException e) {
            // do nothing, test passes
        }
    }

    @Test 
    public void testClosingAlreadyClosedAccountFails() {
        BankAccount testAccount = new BankAccount(); 
        testAccount.closeAccount(); 
        try {
            testAccount.closeAccount(); 
            fail(); 
        } catch (IllegalStateException e) {
            // do nothing, test passes
        }
    }

    @Test 
    public void testClosingOneAccountDoesNotAffectAnother() {
        BankAccount testAccount1 = new BankAccount(); 
        BankAccount testAccount2 = new BankAccount(); 

        testAccount1.deposit(50, "Deposit");
        testAccount2.closeAccount();
        assertEquals(50, testAccount1.getBalance(), 0.01);
        assertFalse(testAccount1.getIsClosed());
        assertTrue(testAccount2.getIsClosed());
    }
  
    @Test
    public void testNewAccountHasZeroBalance() {
        BankAccount account = new BankAccount();
        assertEquals(0, account.getBalance(), 0.01);
    }

    @Test
    public void testNewAccountHasEmptyName() {
        BankAccount account = new BankAccount();
        assertEquals("", account.getName());
    }

    @Test
    public void testNameAccount() {
        BankAccount account = new BankAccount();
        account.setName("Savings");
        assertEquals("Savings", account.getName());
    }

    @Test
    public void testAccountsCanHaveDifferentNames() {
        BankAccount checking = new BankAccount();
        BankAccount savings = new BankAccount();
        checking.setName("Checking");
        savings.setName("Savings");
        assertEquals("Checking", checking.getName());
        assertEquals("Savings", savings.getName());
    }

    @Test
    public void testCheckBalanceForAnyAccountActivelyPossessed() {
        BankAccount testAccount1 = new BankAccount(); 
        BankAccount testAccount2 = new BankAccount(); 

        testAccount1.deposit(50, "Deposit");
        testAccount2.deposit(120, "Deposit");

        assertEquals(50, testAccount1.getBalance(), 0.01); 
        assertEquals(120, testAccount2.getBalance(), 0.01); 
    }
      
    @Test
    public void testWithdraw() {
        BankAccount testAccount = new BankAccount();
        testAccount.deposit(100, "Deposit");
        testAccount.withdraw(50, "Withdraw");
        assertEquals(50, testAccount.getBalance(), 0.01);
    }

    @Test
    public void testInvalidWithdraw() {
        BankAccount testAccount = new BankAccount();
        testAccount.deposit(100, "Deposit");
        try {
            testAccount.withdraw(150, "Withdraw");
            fail();
        } catch (IllegalArgumentException e) {
            //do nothing, test passes
        }
    }

    @Test 
    public void testWithdrawFromClosedAccountFails() {
        BankAccount testAccount = new BankAccount(); 
        testAccount.closeAccount(); 
        try {
            testAccount.withdraw(150, "Withdraw");
            fail();
        } catch (IllegalStateException e) {
            //do nothing, test passes
        }
    }

    @Test
    public void testNewAccountHasEmptyTransactionHistory() {
        BankAccount testAccount = new BankAccount();
        assertTrue(testAccount.getTransactionHistory().isEmpty());
    }

    @Test
    public void testTransactionHistoryRecordsDepositAndWithdraw() {
        BankAccount testAccount = new BankAccount();
        testAccount.deposit(100, "Deposit");
        testAccount.withdraw(40, "Withdraw");

        List<String> history = testAccount.getTransactionHistory();
        assertEquals(2, history.size());
        assertTrue(history.get(0).endsWith("Deposit: 100.0"));
        assertTrue(history.get(1).endsWith("Withdraw: 40.0"));
    }

    @Test
    public void testTransactionHistoryShowsDateAndTime() {
        BankAccount testAccount = new BankAccount();
        testAccount.deposit(100, "Deposit");

        String entry = testAccount.getTransactionHistory().get(0);
        assertTrue(entry.matches("\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2} Deposit: 100.0"));
    }

    @Test
    public void testFailedWithdrawDoesNotRecordTransaction() {
        BankAccount testAccount = new BankAccount();
        testAccount.deposit(50, "Deposit");
        try {
            testAccount.withdraw(100, "Withdraw");
            fail();
        } catch (IllegalArgumentException e) {
            // expected
        }
        assertEquals(1, testAccount.getTransactionHistory().size());
        assertTrue(testAccount.getTransactionHistory().get(0).endsWith("Deposit: 50.0"));
    }

    @Test
    public void testViewTransactionHistoryOfClosedAccountFails() {
        BankAccount testAccount = new BankAccount();
        testAccount.closeAccount();
        try {
            testAccount.getTransactionHistory();
            fail();
        } catch (IllegalStateException e) {
            // do nothing, test passes
        }
    }
    
    @Test
    public void testTransfer() {
        BankAccount fromAccount = new BankAccount();
        BankAccount toAccount = new BankAccount();
        fromAccount.deposit(100, "Deposit");
        toAccount.deposit(20, "Deposit");

        fromAccount.transfer(toAccount, 40);

        assertEquals(60, fromAccount.getBalance(), 0.01);
        assertEquals(60, toAccount.getBalance(), 0.01);
        assertTrue(fromAccount.getTransactionHistory().get(1).endsWith("Transfer Out: 40.0"));
        assertTrue(toAccount.getTransactionHistory().get(1).endsWith("Transfer In: 40.0"));
    }
    
    @Test
    public void testTransferWithInsufficientFundsFails() {
        BankAccount fromAccount = new BankAccount();
        BankAccount toAccount = new BankAccount();
        fromAccount.deposit(50, "Deposit");
        try {
            fromAccount.transfer(toAccount, 75);
            fail();
        } catch (IllegalArgumentException e) {
            //do nothing, test passes
        }
        assertEquals(50, fromAccount.getBalance(), 0.01);
        assertEquals(0, toAccount.getBalance(), 0.01);
    }

    @Test
    public void testTransferFromClosedAccountFails() {
        BankAccount fromAccount = new BankAccount();
        BankAccount toAccount = new BankAccount();
        fromAccount.deposit(100, "Deposit");
        fromAccount.closeAccount();
        try {
            fromAccount.transfer(toAccount, 40);
            fail();
        } catch (IllegalStateException e) {
            //do nothing, test passes
        }
        assertEquals(0, toAccount.getBalance(), 0.01);
    }

    @Test
    public void testTransferToClosedAccountFails() {
        BankAccount fromAccount = new BankAccount();
        BankAccount toAccount = new BankAccount();
        fromAccount.deposit(100, "Deposit");
        toAccount.closeAccount();
        try {
            fromAccount.transfer(toAccount, 40);
            fail();
        } catch (IllegalStateException e) {
            //do nothing, test passes
        }
        assertEquals(100, fromAccount.getBalance(), 0.01);
    }
}
