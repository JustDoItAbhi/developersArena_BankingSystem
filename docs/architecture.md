# Architecture Document

#Overview
The Java Banking System Simulation is built with a focus on clean, object oriented design, 
utilizing standard GoF design patterns to handle complexity and scalability.

#Design Patterns Used

1. Singleton Pattern:
   `BankingOperationsServices` is a Singleton. This ensures that there is only one central registry of accounts, 
customers, and transactions running at any given time.

2. Factory Pattern:
   `AccountFactory` and `TransactionFactory` decouple the instantiation logic from the business logic. 
`AccountFactory` can create `SavingsAccount`, `CurrentAccount`, `FixedDepositAccount`, and `LoanAccount`.

3. Builder Pattern:
   `Customer.Builder` and `Transaction.Builder` handle the construction of complex objects with multiple 
optional parameters (e.g. email, phone, timestamp, description) ensuring immutability where necessary.

4. Strategy Pattern:
   `InterestStrategy` interface defines how interest is calculated. Concrete implementations
(`SavingsInterestStrategy`, `FixedDepositInterestStrategy`, etc.) allow dynamic swapping of interest logic without altering the account classes.

5. Observer Pattern:
   `TransactionObserver` acts as an event listener. `LoggingObserver` implements this to log 
high value transactions dynamically when they occur in the `BankingOperationsServices`.

# Java 8+ Features
- Streams API: Extensively used in `BankingOperationsServices` to calculate `getTotalAssets`, filter `getHighValueAccounts`, and compute `getAccountTypeDistribution`.
- Lambdas: Used with Streams and Optional (`orElseThrow()`).
- Optional: Used in `findAccount` and `findCustomer` to handle null safety.
- DateTime API: `LocalDateTime` and `LocalDate` are used in `Transaction` and `Account` classes to accurately represent and compute durations (like maturity dates).

# Testing Strategy
Unit tests are built with JUnit 5. The core `BankingOperationsServicesTest` validates the core logic, such as customer creation, account opening, depositing, and checking limits.

# Performance Considerations
- Streams: Parallel streams could be used if the dataset grows exceptionally large. Currently, sequential streams are optimized for typical collections.
- Data Structures: `HashMap` provides O(1) time complexity for `findAccount` and `findCustomer` lookups.
