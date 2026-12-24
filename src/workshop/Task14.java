package workshop;

public class Task14 {
	public static void main(String[] args) {
		String[] inputs = {"abc", null};
		for (String item : inputs) {
			try {
				int parsed = Integer.parseInt(item.trim());
				System.out.println("Parsed: " + parsed);
			} catch (NumberFormatException | NullPointerException e) {
				System.out.println("Multi-catch handled: " + e.getClass().getSimpleName());
			}
		}
	}
}
