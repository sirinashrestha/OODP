package tutorial;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class task3 {

    public static void main(String[] args) {

        try {
            File file = new File("data.txt");
            Scanner sc = new Scanner(file);

            System.out.println("File opened successfully.");

            sc.close();

        } catch (FileNotFoundException e) {
            System.out.println("File not found!");
        }
    }
}