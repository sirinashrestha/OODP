package workshop;

public class Task24 {
	public static void main(String[] args) {
		int[] divisors = {5, 0, 2};
		int total = 100;

		for (int d : divisors) {
			try {
				System.out.println(total + " / " + d + " = " + (total / d));
			} 
			catch (ArithmeticException e) {
				System.out.println("Skipped invalid divisor (0) without crashing.");
			}
		}

		System.out.println("All items processed reliably.");
	}
}
