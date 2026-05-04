# Banking System Simulation

A comprehensive banking system simulation built in Java 8+.

**Features**
* 10+ Banking Operations: Account creation, deposit, withdrawal, transfer, loan application, investments, etc.
* Uses Java 8+ features: Streams, Lambdas, Optional, DateTime API.
* Implements design patterns: Singleton, Factory, Builder, Strategy, Observer.
* Data persistence using standard Java serialization.
* Comprehensive exception handling.
* Unit tests with JUnit 5.


**Setup Instructions**
1. Ensure Java 11+ is installed.
2. Install Maven.
3. Run mvn clean install to build the project and run tests.
4. Run mvn exec:java -Dexec.mainClass="com.bankingsystem.Main" to start the simulation.


## **Project Structure**

src/main/java: Source code
src/test/java: Unit tests
data/: Saved system state
logs/: Application logs
docs/: Additional documentation