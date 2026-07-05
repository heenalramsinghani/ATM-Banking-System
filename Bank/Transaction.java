package Bank;
import java.time.LocalDateTime;

public class Transaction {
	private final TransactionType type;
	private final double amount;
	private final double balance;
	private final LocalDateTime timestamp;

	public Transaction(TransactionType type, double amount, double balance, LocalDateTime timestamp) {
		this.type = type;
		this.amount = amount;
		this.balance = balance;
		this.timestamp = timestamp;
	}

	public String toString() {
		return "[ Type :" +type+ ", Amount :" +amount+ ", Balance :" +balance+ ", TimeStamp :" +timestamp+ "]";
	}
	
}