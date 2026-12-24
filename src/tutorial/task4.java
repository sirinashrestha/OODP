package tutorial;


public class task4 {

    public static void main(String[] args) {

        String[] names = {
            "Aaska", "Krispa", "Ram", "Sita", "Hari"
        };

        try {
            System.out.println(names[5]);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid array index! Please access an index between 0 and 4.");
        }
    }
}