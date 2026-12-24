package workshop;

import java.io.IOException;

public class Task25 {
	static void validateUsername(String username) {
		if (username == null || username.isEmpty()) {
			throw new IllegalArgumentException("Username cannot be empty.");
		}
		System.out.println("Username accepted: " + username);
	}

	static void syncUser() throws IOException {
		throw new IOException("Network timeout while syncing user.");
	}

	public static void main(String[] args) {
		try {
			validateUsername("");
		} 
		catch (IllegalArgumentException e) {
			System.out.println("Caught from throw: " + e.getMessage());
		}

		try {
			syncUser();
		} 
		catch (IOException e) {
			System.out.println("Caught from throws: " + e.getMessage());
		}
	}
}
