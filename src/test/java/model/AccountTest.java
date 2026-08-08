package model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AccountTest {

    @Test
    void depositPositiveAmountIncreasesBalance() {
        Account account = new Account("A001", "Alice");

        boolean result = account.deposit(100.0);

        assertTrue(result);
        assertEquals(100.0, account.getBalance(), 0.0001);
        assertEquals(1, account.getTransactions().size());
    }

    @Test
    void depositNegativeAmountShouldFail() {
        Account account = new Account("A002", "Bob");

        boolean result = account.deposit(-50.0);

        assertFalse(result);
        assertEquals(0.0, account.getBalance(), 0.0001);
        assertTrue(account.getTransactions().isEmpty());
    }

    @Test
    void withdrawWithEnoughBalanceWorks() {
        Account account = new Account("A003", "Carol", 200.0);

        boolean result = account.withdraw(50.0);

        assertTrue(result);
        assertEquals(150.0, account.getBalance(), 0.0001);
        assertEquals(1, account.getTransactions().size());
    }

    @Test
    void withdrawMoreThanBalanceShouldFail() {
        Account account = new Account("A004", "Dave", 20.0);

        boolean result = account.withdraw(50.0);

        assertFalse(result);
        assertEquals(20.0, account.getBalance(), 0.0001);
        assertTrue(account.getTransactions().isEmpty());
    }
}