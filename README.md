# ATM Banking System — Core Java

A console-based banking system built to demonstrate real-world application of Core Java concepts including OOP design, multithreading, and thread safety.

---

## Concepts Demonstrated

- **OOP Design** — Single Responsibility Principle, Encapsulation, Inheritance, Data Hiding
- **Multithreading** — Multiple threads simulating simultaneous ATM withdrawals
- **Race Conditions** — Demonstrated and resolved using `synchronized` methods
- **Custom Exceptions** — Meaningful error handling with `InvalidAmountException`, `InsufficientFundsException`, `AccountNotFoundException`
- **Singleton Pattern** — `Bank` class ensures only one instance manages all accounts
- **Immutability** — `Transaction` records cannot be modified after creation
- **Packages** — Code organized by responsibility

---

## Project Structure

```
ATM/
├── Accounts/
│   ├── BankAccount.java       # Core account with deposit, withdraw, transaction history
│   └── SavingsAccount.java    # Extends BankAccount with interest functionality
├── Bank/
│   ├── Bank.java              # Singleton managing all accounts and transfers
│   ├── Transaction.java       # Immutable transaction record
│   └── TransactionType.java   # Enum — DEPOSIT / WITHDRAW
├── CustomExceptions/
│   ├── InvalidAmountException.java
│   ├── InsufficientFundsException.java
│   └── AccountNotFoundException.java
├── Simulation/
│   ├── ATMSimulation.java     # Demonstrates race condition with two concurrent threads
│   └── ATMTask.java           # Runnable task representing one ATM user
└── Main.java                  # Entry point
```

---

## How to Compile and Run

```bash
javac Accounts/*.java Bank/*.java CustomExceptions/*.java Simulation/*.java Main.java
java Main
```

To run the multithreading simulation:

```bash
java Simulation.ATMSimulation
```

---

## Key Design Decisions

- `BankAccount` methods are `synchronized` to prevent race conditions when multiple threads access the same account
- `Transaction` is immutable — once recorded, a transaction cannot be modified
- `getTransactionHistory()` returns an unmodifiable list — enforcing Principle of Least Privilege
- `Bank` uses double-checked locking Singleton to ensure thread-safe single instantiation
