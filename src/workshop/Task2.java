package workshop;

public class Task2 {

	public static void main(String[] args) {
		try {
			int a = 4;
			int b = 0;
			
			int result = a/b;
			System.out.println("Result: " + result);
		}
		
		catch(ArithmeticException e) {
			System.out.println("Cannot divide by zero.");
		}
		
		System.out.println("Program continues..");

	}

}
