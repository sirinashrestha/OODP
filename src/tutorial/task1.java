package tutorial;
import java.util.ArrayList;

public class task1 {

	public static void main(String[] args) {
		
	try {
        ArrayList<Integer> numbers = new ArrayList<>();
        throw new OutOfMemoryError("Memory limit reached");

    } 
	catch (OutOfMemoryError e) {
        System.out.println("OutOfMemoryError: " + e.getMessage());
    }

    try {
        int result = 10 / 0;
        System.out.println(result);

    } 
    catch (ArithmeticException e) {
        System.out.println("Cannot divide by zero.");
    }
}
}
