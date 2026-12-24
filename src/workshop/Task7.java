package workshop;

public class Task7 {

	public static void main(String[] args) {
		try {
			int[] nums = {10, 20};
			int result = nums[3] / 2;
			System.out.println("Result: " + result);
		}
		catch (ArithmeticException e) {
			System.out.println("Arithmetic error occurred.");
		} 
		catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Array index is out of range.");
		} 
		catch (Exception e) {
			System.out.println("General exception: " + e.getMessage());
		}
	}

}
