package workshop;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Task22 {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		System.out.print("Enter filename: ");
		String fileName = input.nextLine();

		try (Scanner fileScanner = new Scanner(new File(fileName))) {
			while (fileScanner.hasNextLine()) {
				System.out.println(fileScanner.nextLine());
			}
		} 
		catch (FileNotFoundException e) {
			System.out.println("File not found: " + fileName);
		} 
		finally {
			input.close();
		}
	}
}
