package CustomExceptions;

public class InvalidAmountException extends RuntimeException {

	public InvalidAmountException(String msg) {
		super(msg);
	}

}