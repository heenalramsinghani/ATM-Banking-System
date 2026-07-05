package Accounts;

public class SavingsAccount extends BankAccount {

	private double interest_rate;

	public SavingsAccount(String account_number, String holder_name, double balance, double interest_rate) {
		super(account_number,holder_name,balance);
		this.interest_rate = interest_rate;
	}

	public void applyInterest() {

		double amount = getBalance()*((double)interest_rate/100);
		deposit(amount);

	}
}