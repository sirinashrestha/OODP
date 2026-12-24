package tutorial;

import java.io.FileReader;
import java.io.IOException;

public class task7 {

    public static void main(String[] args) {

        try {
            FileReader file = new FileReader("data.txt");

            System.out.println("File opened successfully.");

            try {
                int num1 = 10;
                int num2 = 0;

                int result = num1 / num2;

                System.out.println("Result: " + result);

            } catch (ArithmeticException e) {
                System.out.println("Cannot divide by zero!");
            }

            file.close();

        } catch (IOException e) {
            System.out.println("File could not be opened!");
        }
    }
}