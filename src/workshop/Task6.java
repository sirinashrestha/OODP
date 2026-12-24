package workshop;

import java.util.Scanner;

class NegativeNumberException extends Exception {
	public NegativeNumberException(String message) {
		super(message);
	}
}

public class Task6 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try {
			System.out.print("Enter a non-negative integer: ");
			int num = sc.nextInt();
			if (num < 0) {
				throw new NegativeNumberException("Negative numbers are not allowed: " + num);
			}
			System.out.println("You entered: " + num);
		} catch (NegativeNumberException e) {
			System.out.println("Custom Exception caught: " + e.getMessage());
		} finally {
			sc.close();
		}
	}
}

