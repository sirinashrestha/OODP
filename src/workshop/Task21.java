package workshop;

import java.io.FileReader;
import java.io.IOException;

public class Task21 {
	public static void main(String[] args) {
		FileReader reader = null;
		try {
			reader = new FileReader("data.txt");
			System.out.println("First character code: " + reader.read());
		} catch (IOException e) {
			System.out.println("I/O error: " + e.getMessage());
		} finally {
			if (reader != null) {
				try {
					reader.close();
					System.out.println("FileReader closed in finally.");
				} catch (IOException e) {
					System.out.println("Failed to close FileReader: " + e.getMessage());
				}
			} else {
				System.out.println("Finally reached; no open stream to close.");
			}
		}
	}
}
