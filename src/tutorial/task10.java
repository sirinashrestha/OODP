package tutorial;

import java.io.FileReader;
import java.io.IOException;

public class task10 {

    static void readData() throws IOException {

        FileReader file = new FileReader("data.txt");

        System.out.println("File opened successfully.");

        file.close();
    }

    public static void main(String[] args) {

        try {
            readData();

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}