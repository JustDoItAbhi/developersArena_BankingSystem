package com.bankingsystem.service;

import com.bankingsystem.exception.InsufficientFundsException;
import com.bankingsystem.model.Account;
import com.bankingsystem.model.Customer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BankingOperationsServicesTest {
private  BankingOperationsServices system;
    @BeforeEach
    public void setUp() {
        BankingOperationsServices.setInstance(null);
        system = BankingOperationsServices.getInstance();
    }

    @Test
    public void testCustomerRegistration() {
        Customer c = new Customer.CustomerBuilder("C1", "Test User").build();
        system.registerCustomer(c);
        assertTrue(system.findCustomer("C1").isPresent());
    }

    @Test
    public void testAccountCreation() {
        Customer c = new Customer.CustomerBuilder("C1", "Test User").build();
        system.registerCustomer(c);
        Account acc = system.openAccount("SAVINGS", "C1", 1000.0);

        assertNotNull(acc);
        assertEquals(1000.0, acc.getBalance());
        assertEquals("SAVINGS", acc.getType().name());
    }

    @Test
    public void testDepositAndWithdrawal() {
        Customer c = new Customer.CustomerBuilder("C1", "Test User").build();
        system.registerCustomer(c);
        Account acc = system.openAccount("SAVINGS", "C1", 1000.0);

        system.deposit(acc.getAccountNumber(), 500.0);
        assertEquals(1500.0, acc.getBalance());

        system.withdraw(acc.getAccountNumber(), 200.0);
        assertEquals(1300.0, acc.getBalance());
    }

    @Test
    public void testInsufficientFunds() {
        Customer c = new Customer.CustomerBuilder("C1", "Test User").build();
        system.registerCustomer(c);
        Account acc = system.openAccount("SAVINGS", "C1", 100.0);

        assertThrows(InsufficientFundsException.class, () -> {
            system.withdraw(acc.getAccountNumber(), 200.0);
        });
    }
}