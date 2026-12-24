package workshop;

public class Task1 {

	public static void main(String[] args) {
		try {
			int result =10/0;
		}
		catch(ArithmeticException e) {
			System.out.println("Exception caught" + e);
		}
		
		try {
			causeError();
		}
		catch(StackOverflowError e){
			System.out.println("Error occured: Stack overflow");
		}
	}
	
	static void causeError() {
		causeError();
	}

}