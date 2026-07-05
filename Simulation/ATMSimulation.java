package Simulation;

import CustomExceptions.InvalidAmountException;
import CustomExceptions.InsufficientFundsException;
import Accounts.BankAccount;

public class ATMSimulation {

	BankAccount b = new BankAccount("b101","hk",1000);

	public void MultiThreading() {
 
		ATMTask heenalAtm = new ATMTask(b, "heenal");
		Thread heenalTask = new Thread(heenalAtm);

		ATMTask kushalAtm = new ATMTask(b, "kushal");
		Thread kushalTask = new Thread(kushalAtm);

		heenalTask.start();
		kushalTask.start();

	}

	public static void main(String[] args) {
		
		ATMSimulation mt = new ATMSimulation();

		mt.MultiThreading(); 
	}
}