package tutorial;

public class taskk {

	public static void main(String[] args) {
		Student s = new Student();
		s.age=18;
		
		try {
			s.checkAge();
		}
		catch (AgeException e) {
			System.out.println(e.getMessage());
		}

	}

}

class AgeException extends RuntimeException{
	public AgeException(String message) {
		super(message);
	}
}

class Student{
	int age;
	void checkAge() throws AgeException{
		if (age < 18) {
			throw new AgeException("Student must be greater than 18");
		}
		else {
			System.out.println("Student is eligible");
		}
		
	}
}
