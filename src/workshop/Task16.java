package workshop;

public class Task16 {
	static void process() {
		try {
			int result = 5 / 0;
			System.out.println(result);
		} catch (ArithmeticException e) {
			System.out.println("Logged in process(): " + e.getMessage());
			throw e;
		}
	}

	public static void main(String[] args) {
		try {
			process();
		} 
		catch (ArithmeticException e) {
			System.out.println("Caught rethrown exception in main(): " + e.getMessage());
		}
	}
}
