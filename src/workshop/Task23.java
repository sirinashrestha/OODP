package workshop;

class InsufficientBalanceException extends Exception {
	public InsufficientBalanceException(String message) {
		super(message);
	}
}

class InvalidAmountException extends Exception {
	public InvalidAmountException(String message) {
		super(message);
	}
}

public class Task23 {
	static double balance = 500.0;

	static void withdraw(double amount) throws InsufficientBalanceException, InvalidAmountException {
		if (amount <= 0) {
			throw new InvalidAmountException("Withdrawal amount must be positive.");
		}
		if (amount > balance) {
			throw new InsufficientBalanceException("Insufficient balance. Available: " + balance);
		}
		balance -= amount;
		System.out.println("Withdrawn: " + amount + ", Remaining: " + balance);
	}

	public static void main(String[] args) {
		double[] requests = {-50, 800, 200};
		for (double req : requests) {
			try {
				withdraw(req);
			} catch (InvalidAmountException | InsufficientBalanceException e) {
				System.out.println("Transaction failed: " + e.getMessage());
			}
		}
	}
}
