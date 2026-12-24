package workshop;
import java.util.*;

public class Task9 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try {
			System.out.print("Enter marks (0-100): ");
			int marks = sc.nextInt();
			if (marks < 0 || marks > 100) {
				throw new IllegalArgumentException("Marks must be between 0 and 100.");
			}
			System.out.println("Valid marks: " + marks);
		} 
		catch (IllegalArgumentException e) {
			System.out.println("Exception thrown: " + e.getMessage());
		} 
		finally {
			sc.close();
		}

	}

}
