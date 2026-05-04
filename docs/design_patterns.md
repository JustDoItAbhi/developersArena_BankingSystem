#  Teacher's Guide: Understanding Design Patterns in Our Banking System

Hello class! Today we are going to dive into the architecture of the Banking System Simulation we just built. Writing code that *works* is only half the battle. Writing code that is *maintainable*, *scalable*, and *easy to understand* is what makes you a professional software engineer.

To achieve this, we used five classic Gang of Four (GoF) Design Patterns. Let's break down exactly why we used them and where they fit into our code.

---

# 1. Singleton Pattern 
Where we used it: `BankingOperationsServices.java`

The Problem: Imagine a real-world bank branch. It has one central vault and one central ledger. What would happen if, in our code, every time a teller wanted to process a transaction, they accidentally created a brand new `BankingOperationsServices` ledger? The balances would be completely out of sync, and we'd lose track of millions of dollars!

Why we used it here:
The Singleton pattern ensures that a class has only one instance globally and provides a single point of access to it. We made the constructor of `BankingOperationsServices` `private` and provided a `getInstance()` method.
*   Result: No matter where we are in our application, when we call `BankingOperationsServices.getInstance()`, we are guaranteed to be working with the exact same list of accounts and customers.

---

#2. Factory Pattern 
Where we used it: `AccountFactory.java` and `TransactionFactory.java`

The Problem: Look at how many account types we have: `SavingsAccount`, `CurrentAccount`, `FixedDepositAccount`, and `LoanAccount`. If we just used the `new` keyword everywhere in our code (e.g., `new SavingsAccount(...)`), our main logic would be tightly coupled to these specific classes. If we ever wanted to change how a `SavingsAccount` is initialized, we'd have to hunt down every single `new` keyword across our entire codebase!

Why we used it here:
The Factory pattern abstracts away the creation logic. Our `BankingOperationsServices` just asks the `AccountFactory`: *"Hey, create a SAVINGS account for customer C123."* It doesn't need to know *how* the `SavingsAccount` is constructed or what interest strategy it needs behind the scenes.
*   Result: If we add a new `CryptoAccount` tomorrow, we only have to update the `AccountFactory`. The rest of our banking system remains completely untouched. This is the Single Responsibility Principle in action!

---

# 3. Builder Pattern 
Where we used it: `Customer.Builder` and `Transaction.Builder`

The Problem: Think about a `Customer`. A customer has an ID, a name, an email, a phone number, and a physical address. Sometimes a customer provides an email, sometimes they don't.
If we used a standard constructor, we'd end up with what we call the Telescoping Constructor Anti-pattern:
```java

Customer c = new Customer("C-1", "John", null, "555-1234", "123 Main St"); 
```

Why we used it here:
The Builder pattern allows us to construct complex objects step-by-step. It makes the code incredibly readable and allows us to easily handle optional parameters.
```java
// Look how beautiful and clear this is!
Customer c = new Customer.CustomerBuilder("C-1", "John Doe")
    .email("john@example.com")
    .phone("555-1234")
    .build();
```
*   Result: We achieve immutability (the `Customer` object can't be easily modified after creation) and crystal-clear readability when setting up complex objects.

---

# 4. Strategy Pattern 
Where we used it: `InterestStrategy.java` (`SavingsInterestStrategy`, `FixedDepositInterestStrategy`, etc.)

The Problem: Different accounts calculate interest differently. We *could* have just put an `if/else` block inside our `Account` class:
```java
if (this.type == AccountType.SAVINGS) { return balance * 0.04; }
else if (this.type == AccountType.FIXED_DEPOSIT) { return balance * 0.065; }
```
But what happens when the bank introduces 10 new promotional account types? That `if/else` block becomes a massive, unreadable nightmare.

Why we used it here:
The Strategy pattern lets us encapsulate algorithms (in this case, math formulas) into their own separate classes that implement a common interface (`InterestStrategy`). We then pass the specific strategy into the account via the Factory.
*   Result: This follows the Open/Closed Principle—our system is open for extension (we can easily add new interest strategies) but closed for modification (we never have to edit the `Account` class to change interest math).

---

# 5. Observer Pattern 
Where we used it: `TransactionObserver.java` and `LoggingObserver.java`

The Problem: Let's say the bank wants to send a text message to a customer every time a withdrawal over $10,000 occurs, alert the fraud department for transactions over $50,000, and log *everything* to a database.
If we put all that code inside the `withdraw()` method, the `withdraw()` method would be thousands of lines long and would have to know about SMS APIs, fraud systems, and databases!

Why we used it here:
The Observer pattern establishes a "publish-subscribe" relationship. The `BankingOperationsServices` simply "publishes" the fact that a transaction happened: `notifyObservers(transaction)`.
The `LoggingObserver` "subscribes" to these events. When it hears about a transaction, it decides on its own to log it.
*   Result: The core banking logic doesn't care *who* is listening. We can add an `SmsAlertObserver` tomorrow without ever touching the `withdraw()` method. We decoupled the core business logic from side effects.

---

#Conclusion
By using these patterns, we transformed a basic Java program into a flexible, enterprise-grade architecture. 
If you understand *why* we used these patterns here, you are well on your way to becoming a Senior Software Engineer! Class dismissed! 
