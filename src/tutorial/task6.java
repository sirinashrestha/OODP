package tutorial;

import java.util.Scanner;
import java.util.InputMismatchException;

public class task6 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter an integer: ");
            int num = sc.nextInt();

            int result = 100 / num;

            System.out.println("Result: " + result);

        } catch (InputMismatchException e) {
            System.out.println("Please enter an integer!");

        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero!");

        } finally {
            sc.close();
        }
    }
}