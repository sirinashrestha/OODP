package workshop;

class InvalidAgeException extends Exception {
	public InvalidAgeException(String message) {
		super(message);
	}
}

public class Task18 {
	static void checkEligibility(int age) throws InvalidAgeException {
		if (age < 18) {
			throw new InvalidAgeException("Age " + age + " is below 18. Not eligible.");
		}
		System.out.println("Age " + age + " is eligible.");
	}

	public static void main(String[] args) {
		try {
			checkEligibility(15);
		}
		catch (InvalidAgeException e) {
			System.out.println("Caught InvalidAgeException: " + e.getMessage());
		}
	}
}
