package workshop;

public class Task8 {

	public static void main(String[] args) {
		try {
			System.out.println("Outer try started.");
			try {
				int result = 20 / 0;
				System.out.println(result);
			} 
			catch (ArithmeticException e) {
				System.out.println("Inner catch: Cannot divide by zero.");
			}

			int[] arr = new int[2];
			arr[4] = 99;
		} 
		catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Outer catch: Invalid array index.");
		}

	}

}
