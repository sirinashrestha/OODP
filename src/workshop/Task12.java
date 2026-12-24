package workshop;

public class Task12 {
	static int testReturn(boolean fail) {
		try {
			if (fail) {
				int x = 1 / 0;
			}
			return 100;
		} catch (ArithmeticException e) {
			return -1;
		} finally {
			System.out.println("finally ran before returning (fail=" + fail + ")");
		}
	}

	public static void main(String[] args) {
		System.out.println("Returned: " + testReturn(false));
		System.out.println("Returned: " + testReturn(true));

	}

}
