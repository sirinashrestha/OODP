package workshop;

class CustomCheckedException extends Exception {
	public CustomCheckedException(String message) {
		super(message);
	}
}
public class Task17 {
	static void triggerChecked() throws CustomCheckedException {
		throw new CustomCheckedException("Must be caught or declared.");
	}
	static void triggerUnchecked() {
		throw new IllegalStateException("Checked only at runtime.");
	}

	public static void main(String[] args) {
		try {
			triggerChecked();
		} catch (CustomCheckedException e) {
			System.out.println("Checked: " + e.getMessage());
		}

		try {
			triggerUnchecked();
		}
		catch (IllegalStateException e) {
			System.out.println("Unchecked: " + e.getMessage());
		}
	}
}
