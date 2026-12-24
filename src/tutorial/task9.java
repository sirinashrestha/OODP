package tutorial;

import java.util.Scanner;

public class task9 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter student's marks: ");
            int marks = sc.nextInt();

            if (marks > 100 || marks < 0) {
                throw new ArithmeticException("Invalid marks! Marks must be between 0 and 100.");
            }
            else {
                System.out.println("Valid marks: " + marks);
            }

        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}