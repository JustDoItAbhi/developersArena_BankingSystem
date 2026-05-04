# Banking System User Manual

Welcome to the Banking System Simulation User Manual. This guide provides instructions on how to use the various features of the application.

## Getting Started

1. Start the simulation by running `mvn exec:java -Dexec.mainClass="com.bankingsystem.Main"`.
2. Ensure you have Java 11+ and Maven installed.
3. Upon startup, the system will automatically load any previously saved data from the `data/` directory.

# Core Banking Operations

# Customer Registration
To use banking services, a customer profile must first be registered. The system requires basic information such as Name, Email, Phone, and Address.

# Account Management
- Open an Account: Customers can open various account types, including Savings, Current, and Fixed Deposit accounts. Initial deposits are supported.
- Close an Account: (Coming soon) Accounts with zero balance can be closed.

# Transactions
- Deposit: Add funds to an existing account.
- Withdrawal: Remove funds from an account (subject to sufficient balance).
- Transfer: Move funds from one account to another, instantly.

# Loans and Investments
- Loan Applications: Apply for a loan, creating a special `LoanAccount`.
- Fixed Deposits: Lock in funds for a set term at a higher interest rate.

# Reports
The system can generate monthly statements and system-wide analytics, providing insights into the distribution of assets and high-value accounts.

# Troubleshooting

- Data Loss: Ensure that the `data/` directory is writable. The application saves its state upon graceful shutdown.
- Exceptions: Check the `logs/` directory for detailed error messages regarding unexpected failures or invalid operations.
