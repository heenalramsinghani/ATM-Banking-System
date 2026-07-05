
import CustomExceptions.InvalidAmountException;
import CustomExceptions.InsufficientFundsException;
import CustomExceptions.AccountNotFoundException;
import Accounts.BankAccount;
import Accounts.SavingsAccount;
import Bank.Bank;

public class Main {

	public static void main (String args[]) { 

		BankAccount b1 = new BankAccount("h101","heenal",100);
		SavingsAccount s1 = new SavingsAccount("k101","kushal",200,2.9);


		try{
			s1.deposit(500);
			System.out.println(s1.getBalance());
			s1.withdraw(2000);
		}catch(InvalidAmountException e) {
			System.out.println("Please Enter Valid Amount");
		}catch(InsufficientFundsException e){
			System.out.println("Insufficient Funds!!");
		}finally{
			System.out.println("After operations final balance in savings account : " +s1.getBalance());
		}
		

		System.out.println(s1.getTransactionHistory());


		Bank bank = Bank.getInstance();
		bank.openAccount(b1);
		bank.openAccount(s1);
		bank.openAccount(b1); 
		bank.printAllAccounts();
		// bank.closeAccount("h101");
		bank.printAllAccounts();
		try {
			bank.findAccount("h101"); 
		} catch(AccountNotFoundException e) {
			System.out.println("Account Not Found");
		}

		System.out.println("Balance of b1 before :" +b1.getBalance());
		System.out.println("Balance of s1 before :" +s1.getBalance());
		bank.transfer("h101","k101",100);
		System.out.println("Balance of b1 after :" +b1.getBalance());
		System.out.println("Balance of s1 after :" +s1.getBalance());

	}
}