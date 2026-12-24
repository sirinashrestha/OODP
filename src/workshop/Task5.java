package workshop;

public class Task5 {

	public static void main(String[] args) {
		try {
			Class.forName("com.example.UnknownClass");
		} 
		catch (ClassNotFoundException e) {
			System.out.println("Checked Exception caught: " + e);
		}

		try {
			int num = Integer.parseInt("abc");
			System.out.println(num);
		} 
		catch (NumberFormatException e) {
			System.out.println("Unchecked Exception caught: " + e);
		}
	}
}

