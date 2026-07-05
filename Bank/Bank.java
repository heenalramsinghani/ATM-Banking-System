package Bank;

import CustomExceptions.AccountNotFoundException;
import Accounts.BankAccount;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class Bank {
	private static Bank instance;
	private ArrayList<BankAccount> accounts;

	private Bank() {
		accounts = new ArrayList<>();
	}

	public static Bank getInstance() {
		if(instance == null) {
			synchronized(Bank.class) {
				if(instance == null) {
					instance = new Bank();
				}
			}
		}

		return instance;
	}

	public void openAccount(BankAccount account) {
		for(BankAccount acc : accounts) {
			if(acc.getAccountNumber().equals(account.getAccountNumber())) {
				System.out.println("Account alrady exists");
				return;
			}
		}
		accounts.add(account);

	}

	public void closeAccount(String accountNumber) {
		for(int i = 0; i < accounts.size(); i++) {
		    if(accounts.get(i).getAccountNumber().equals(accountNumber)) {
		        accounts.remove(i);
		        return;
		    }
		}
		throw new AccountNotFoundException("Account Not Found");
	}

	public BankAccount findAccount(String accountNumber) {
		for(BankAccount acc : accounts) {
			if(acc.getAccountNumber().equals(accountNumber)) {
				return acc;
			}
		}
		throw new AccountNotFoundException("Account Not Found");
	}

	public List<BankAccount> getAllAccounts() {
		return Collections.unmodifiableList(accounts);
	}

	public void printAllAccounts() {
		for(BankAccount acc : accounts) {
			System.out.println(acc);
		}
	}

	public void transfer(String fromAccountNumber, String toAccountNumber, double amount) {
		BankAccount from = findAccount(fromAccountNumber);
		BankAccount to = findAccount(toAccountNumber);

		from.withdraw(amount);
		to.deposit(amount);

	}
}