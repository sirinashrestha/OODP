package tutorial;

public class task {

	public static void main(String[] args) {
		Check obj = new Check();
		obj.div();
	}

}

class Check{
	int a=9;
	int b = 0;
	void div() {
		try {
			if (b==0) {
				throw new ArithmeticException("B should be greater than 0");
			}
			else {
				int div = a/b;
				System.out.println(div);
			}
		}
		catch (ArithmeticException e) {
			System.out.println(e.getMessage());
		}
	}
};
