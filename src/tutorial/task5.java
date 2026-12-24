package tutorial;
import java.util.Scanner;
import java.util.InputMismatchException;

public class task5 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter first number: ");
            int num1 = sc.nextInt();

            System.out.print("Enter second number: ");
            int num2 = sc.nextInt();

            int result = num1 / num2;

            System.out.println("Result: " + result);

        } catch (InputMismatchException e) {
            System.out.println("Please enter valid numbers!");

        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero!");

        } finally {
            sc.close();
        }
    }
}