package workshop;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Task19 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try {
			System.out.print("Enter your age: ");
			int age = sc.nextInt();
			System.out.println("Recorded age: " + age);
		} 
		catch (InputMismatchException e) {
			System.out.println("Invalid input. Please enter digits only.");
		} 
		finally {
			sc.close();
		}
	}
}
