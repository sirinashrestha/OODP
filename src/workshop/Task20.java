package workshop;

public class Task20 {
	static void loadConfig() throws Exception {
		try {
			int port = Integer.parseInt("invalid_port");
			System.out.println(port);
		} 
		catch (NumberFormatException cause) {
			throw new Exception("Failed to load server configuration", cause);
		}
	}

	public static void main(String[] args) {
		try {
			loadConfig();
		}
		catch (Exception e) {
			System.out.println("Exception: " + e.getMessage());
			System.out.println("Root cause: " + e.getCause());
		}
	}
}

