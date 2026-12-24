package workshop;

public class Task11 {

	public static void main(String[] args) {
		try {
			int value = 15 / 0;
			System.out.println(value);
		} 
		catch (ArithmeticException e) {
			System.out.println("Caught exception: " + e.getMessage());
		} 
		finally {
			System.out.println("Finally block always executes.");
		}

	}

}
