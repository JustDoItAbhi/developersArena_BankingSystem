# Performance Optimization Examples

This document outlines several performance optimization techniques implemented or considered within the Banking System Simulation.

# 1. Concurrent Transaction Processing

In a high-throughput banking system, processing transactions serially can become a bottleneck. We optimize this by using 
Java's `java.util.concurrent` package to process bulk transactions in parallel.

```java
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.List;

public void processBulkTransactions(List<Transaction> transactions) {
    ExecutorService executor = Executors.newFixedThreadPool(10);
    for (Transaction t : transactions) {
        executor.submit(() -> {
            processTransaction(t);
        });
    }
    executor.shutdown();
}
```

# 2. Using Parallel Streams for Analytics

When generating analytics reports over thousands or millions of accounts, serial stream operations can be slow. Switching 
to parallel streams utilizes multiple CPU cores for heavy aggregations.

```java
public double getTotalAssetsOptimized(List<Account> accounts) {
    return accounts.parallelStream() 
            .filter(a -> !(a instanceof LoanAccount))
            .mapToDouble(Account::getBalance)
            .sum();
}
```

#3. Efficient Data Structures

Using `HashMap` for storing accounts allows O(1) time complexity for `getAccount(accountId)` and `registerCustomer(customer)` operations.
This drastically improves performance compared to searching through an `ArrayList` (O(n)).
```java
private Map<String, Account> accounts = new HashMap<>();
private Map<String, Customer> customers = new HashMap<>();
```
# 4. Connection Pooling (Database)

While this simulation uses file-based persistence for simplicity, a real-world scenario would use a relational database.
To optimize database access, using a connection pool (like HikariCP) avoids the overhead of creating and destroying database 
connections for every query.

# 5. Caching Frequently Accessed Data

For data that doesn't change frequently, such as branch information or supported currency exchange rates, we use caching mechanisms 
to avoid redundant I/O or network calls.

```java
public class Cache {
    private Map<String, Double> exchangeRatesCache = new ConcurrentHashMap<>();

    public double getRate(String currency) {
        return exchangeRatesCache.computeIfAbsent(currency, this::fetchRateFromAPI);
    }
}
```

# 6. Lazy Loading

To reduce the memory footprint and start-up time of the application, we can defer the loading of heavy 
resources or historical transaction data until they are explicitly requested by the user.
