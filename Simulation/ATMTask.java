package Simulation;

import Accounts.BankAccount;
import CustomExceptions.InsufficientFundsException;

public class ATMTask implements Runnable {

	private BankAccount b;
	private String name;

	public ATMTask(BankAccount b, String name) {
		this.b = b;
		this.name = name;
	}

	public void run() {

		try{
			System.out.println("Name : " +name);
			System.out.println(name + ":" +b.getBalance());
			b.withdraw(600);
			System.out.println(name + ":" +b.getBalance());
		} catch(InsufficientFundsException e) {
			System.out.println(name +" : Insufficient Funds!!"); 
		}
	}

}