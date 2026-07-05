package Accounts;

import CustomExceptions.InvalidAmountException;
import CustomExceptions.InsufficientFundsException;
import Bank.Transaction;
import Bank.TransactionType;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;

public class BankAccount {

	private String account_number;
	private String holder_name;
	private volatile double balance;

	ArrayList<Transaction> transactions = new ArrayList<>(); 

	public BankAccount(String account_number, String holder_name, double balance) {
		this.account_number = account_number;
		this.holder_name = holder_name;
		this.balance = balance;
	}

	public synchronized void deposit(double amount) {
		if(amount<0){
			throw new InvalidAmountException("Invalid amount");
		}
		balance += amount;
		transactions.add(new Transaction(TransactionType.DEPOSIT, amount, balance, java.time.LocalDateTime.now()));

	}

	public synchronized void withdraw(double amount) {
		if(balance >= amount) {
			balance -= amount;
			transactions.add(new Transaction(TransactionType.WITHDRAW, amount, balance, java.time.LocalDateTime.now()));
		}else {
			throw new InsufficientFundsException("Insufficient Balance");
		}
	}

	public double getBalance() {
		return balance;
	}

	public String getName() {
		return holder_name;
	}

	public String getAccountNumber() {
		return account_number;
	}

	public List<Transaction> getTransactionHistory() {
		return Collections.unmodifiableList(transactions);
	}

	public String toString() {
		return "[ Account_Number : "+account_number+", Holder_name : "+holder_name+", Balance : "+balance+"]"; 
	}
}