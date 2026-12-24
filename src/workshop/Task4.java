package workshop;

public class Task4 {

	public static void main(String[] args) {
		for (int test = 1; test <= 3; test++) {
			try {
				if (test == 1) {
					int a = 10 / 0;
				} 
				else if (test == 2) {
					int[] arr = {1, 2, 3};
					System.out.println(arr[5]);
				} 
				else {
					String s = null;
					System.out.println(s.length());
				}
			} 
			catch (ArithmeticException e) {
				System.out.println("Caught ArithmeticException: " + e.getMessage());
			} 
			catch (ArrayIndexOutOfBoundsException e) {
				System.out.println("Caught ArrayIndexOutOfBoundsException: " + e.getMessage());
			} 
			catch (NullPointerException e) {
				System.out.println("Caught NullPointerException: " + e.getMessage());
			}
		}
	}
}


