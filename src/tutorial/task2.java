package tutorial;


public class task2 {

    public static void main(String[] args) {

        try {
            int number = 10 / 0;

        } catch (Exception e) {
            System.out.println("Exception class: "+ e.getClass().getName());
        }
    }
}