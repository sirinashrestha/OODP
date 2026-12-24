package workshop;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class Task3 {

	public static void main(String[] args) {
		try {
			int x = 10 / 0;
		} catch (ArithmeticException e) {
			System.out.println("Unchecked Exception: " + e);
		}

		try {
			FileReader fr = new FileReader(new File("missing.txt"));
		} catch (FileNotFoundException e) {
			System.out.println("Checked Exception: " + e);
		}

		try {
			recurse();
		} catch (StackOverflowError e) {
			System.out.println("Error: " + e);
		}
	}

	static void recurse() {
		recurse();
	}
}



