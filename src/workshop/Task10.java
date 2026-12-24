package workshop;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class Task10 {
	static void openFile(String path) throws FileNotFoundException {
		new FileReader(path);
	}

	public static void main(String[] args) {
		try {
			openFile("report.txt");
		} 
		catch (FileNotFoundException e) {
			System.out.println("Handled in main: " + e.getMessage());
		}

	}

}
