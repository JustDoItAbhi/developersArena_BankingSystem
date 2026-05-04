# Technical Reference Documentation

This document serves as the technical reference for developers working on the Banking System Simulation.

#Architecture Overview
The application follows a standard modular architecture. Key packages include:
- `com.bankingsystem.model`: Data entities (Accounts, Customers, Transactions)
- `com.bankingsystem.service`: Core business logic (BankingOperationsServices manager)
- `com.bankingsystem.factory`: Design pattern implementations for object creation
- `com.bankingsystem.strategy`: Pluggable business rules (e.g., Interest calculations)
- `com.bankingsystem.observer`: Event-driven architecture for logging and monitoring

# Key Design Patterns Used

1. Singleton Pattern: Ensures only one instance of `BankingOperationsServices` exists globally, acting as the central registry.
2. Factory Pattern: Centralizes the creation logic for `Account` and `Transaction` instances, keeping instantiation decoupled from usage.
3. Builder Pattern: Used in `Customer` and `Transaction` classes to simplify the construction of objects with many optional parameters.
4. Strategy Pattern: Different account types use different interest calculation strategies, which can be swapped at runtime.
5. Observer Pattern: Logging is handled asynchronously by notifying `TransactionObserver` implementations when events happen.

#Data Persistence
The `DataPersistenceUtil` class manages saving and loading the system's state to disk. We use standard Java Serialization, writing the singleton instance of `BankingOperationsServices` to `data/banking_system.dat`. Ensure all models implement the `Serializable` interface.

#Exception Handling
We define custom exceptions in `com.bankingsystem..exception` (e.g., `InvalidAccountException`, `InsufficientFundsException`). These are used to gracefully reject invalid operations and encapsulate domain-specific errors.

# Clean Code Practices
- Java 8+ Features: We heavily use Streams for data manipulation, Lambdas for functional interfaces, and the Optional class to avoid NullPointerExceptions.
- Documentation: Public interfaces and complex methods should be documented using Javadoc.
- Immutability: Wherever possible, final fields and immutable records are used (e.g., inside `Transaction`).
