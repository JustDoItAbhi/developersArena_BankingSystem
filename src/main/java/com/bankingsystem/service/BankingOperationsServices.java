package com.bankingsystem.service;

import com.bankingsystem.factory.AccountFactory;
import com.bankingsystem.factory.TransactionFactory;
import com.bankingsystem.observer.TransactionObserver;
import com.bankingsystem.exception.InvalidAccountException;
import com.bankingsystem.model.*;

import java.util.*;
import java.util.stream.Collectors;

public class BankingOperationsServices {
    private static final long serialVersionUID = 1L;

    // Singleton instance
    private static BankingOperationsServices instance;

    private Map<String, Account> accounts;
    private Map<String, Customer> customers;
    private transient List<TransactionObserver> observers;
    // singleton private contructor
    private BankingOperationsServices() {
        this.accounts = new HashMap<>();
        this.customers = new HashMap<>();
        this.observers = new ArrayList<>();
    }
    public static BankingOperationsServices getInstance() {
        if (instance == null) {
            instance = new BankingOperationsServices();
        }
        return instance;
    }

    public static void setInstance(BankingOperationsServices loadedInstance) {
        instance = loadedInstance;
    }

    // Observers are transient, need to be re-initialized after load
    public void addObserver(TransactionObserver observer) {
        if (this.observers == null) {
            this.observers = new ArrayList<>();
        }
        this.observers.add(observer);
    }

    private void notifyObservers(Transaction transaction, String accountId) {
        if (this.observers != null) {
            for (TransactionObserver obs : observers) {
                obs.onTransaction(transaction, accountId);
            }
        }
    }

    // 1. Create Customer
    public void registerCustomer(Customer customer) {
        customers.put(customer.getCustomerId(), customer);
    }

    // 2. Open Account
    public Account openAccount(String type, String customerId, double initialBalance, Object... params) {
        if (!customers.containsKey(customerId)) {
            throw new IllegalArgumentException("Customer does not exist.");
        }

        String accountId = "ACC-" + (accounts.size() + 1001);
        Account account = AccountFactory.createAccount(type, accountId, customerId, initialBalance, params);

        accounts.put(accountId, account);
        customers.get(customerId).getAccountIds(accountId);

        if (initialBalance > 0) {
            Transaction t = TransactionFactory.createTransaction(TransactionType.DEPOSIT, initialBalance, "Initial Deposit", accountId);
            account.addTransaction(t);
            notifyObservers(t, accountId);
        }

        return account;
    }

    // 3. Deposit
    public void deposit(String accountId, double amount) {
        Account account = getAccount(accountId);
        account.deposit(amount, "Deposit");
        Transaction t = TransactionFactory.createTransaction(TransactionType.DEPOSIT, amount, "Deposit", accountId);
        account.addTransaction(t);
        notifyObservers(t, accountId);
    }

    // 4. Withdraw
    public void withdraw(String accountId, double amount) {
        Account account = getAccount(accountId);
        account.withdraw(amount, "Withdrawal");
        Transaction t = TransactionFactory.createTransaction(TransactionType.WITHDRAWAL, amount, "Withdrawal", accountId);
        account.addTransaction(t);
        notifyObservers(t, accountId);
    }

    // 5. Transfer
    public void transfer(String fromAccountId, String toAccountId, double amount) {
        Account fromAccount = getAccount(fromAccountId);
        Account toAccount = getAccount(toAccountId);

        fromAccount.withdraw(amount, "Transfer to " + toAccountId);
        toAccount.deposit(amount, "Transfer from " + fromAccountId);

        Transaction tOut = TransactionFactory.createTransaction(TransactionType.TRANSFER_OUT, amount, "Transfer to " + toAccountId, fromAccountId);
        Transaction tIn = TransactionFactory.createTransaction(TransactionType.TRANSFER_IN, amount, "Transfer from " + fromAccountId, toAccountId);

        fromAccount.addTransaction(tOut);
        toAccount.addTransaction(tIn);

        notifyObservers(tOut, fromAccountId);
        notifyObservers(tIn, toAccountId);
    }

    // 6. Check Balance
    public double checkBalance(String accountId) {
        return getAccount(accountId).getBalance();
    }

    // 7. Apply Interest
    public void applyInterestToAll(int days) {
        accounts.values().forEach(acc -> {
            if (acc.isActive()) {
                double interest = acc.calculateInterest(days);
                if (interest > 0) {
                    if (acc instanceof LoanAccount) {
                        ((LoanAccount)acc).withdraw(interest, "Interest Applied");
                    } else {
                        acc.deposit(interest, "Interest Applied");
                        Transaction t = TransactionFactory.createTransaction(TransactionType.INTEREST_APPLIED, interest, "Interest Applied", acc.getAccountNumber());
                        acc.addTransaction(t);
                    }
                }
            }
        });
    }

    public Optional<Account> findAccount(String accountId) {
        return Optional.ofNullable(accounts.get(accountId));
    }

    public Account getAccount(String accountId) {
        return findAccount(accountId)
                .orElseThrow(() -> new InvalidAccountException("Account " + accountId + " not found."));
    }

    public Optional<Customer> findCustomer(String customerId) {
        return Optional.ofNullable(customers.get(customerId));
    }

    // Analytics using Streams
    public List<Account> getHighValueAccounts(double threshold) {
        return accounts.values().stream()
                .filter(account -> account.getBalance() > threshold)
                .sorted(Comparator.comparing(Account::getBalance).reversed())
                .collect(Collectors.toList());
    }

    public double getTotalAssets() {
        return accounts.values().stream()
                .filter(a -> !(a instanceof LoanAccount)) // loans are liabilities depending on perspective
                .mapToDouble(Account::getBalance)
                .sum();
    }

    public Map<AccountType, Long> getAccountTypeDistribution() {
        return accounts.values().stream()
                .collect(Collectors.groupingBy(Account::getType, Collectors.counting()));
    }

    public Collection<Account> getAllAccounts() {
        return accounts.values();
    }

    public Collection<Customer> getAllCustomers() {
        return customers.values();
    }
}
