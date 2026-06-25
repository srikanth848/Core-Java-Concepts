package exceptionHandling;

/*
 * Unchecked exceptions are handled using try {} catch(Exception name) {} blocks
 * 
 ** always a try block should have a catch block
 *
 * a single try block can have multiple catch blocks but
 * - chances of missing the exception coverage
 * - lengthy code
 * - developer should know all the exceptions
 *
 * Instead of mentioning specific exception classes in catch block
 * we can use Exception class (generic)
 * 
 ** Exception is super-class of all exception classes
 *
 * finally {} block is optional
 * finally block will be executed always (whether exception occurred or not)
 * 
 * Use Case
 * - try block is used for opening DB connections or files
 * - catch block is used for handling the exceptions occurred
 * - finally block is used for closing DB connections or closing files
 * 
 */

public class UncheckedExceptionsHandling {
	
	public static void main(String[] args) {
		
		// ArithmeticException
		try {
		System.out.println(100/0);
		}
		catch(ArithmeticException e) {
			System.out.println("Cannot be divided with Zero");
			System.out.println(e);
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
		
		// NullPointerException
		try {
		String s = null;
		System.out.println(s.length());
		}
		catch(Exception e) {
			System.out.println("String cannot be null");
			System.out.println(e);
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
		
		// NumberFormatException
		try {
		String s1 = "Wel";
		System.out.println(Integer.valueOf(s1));
		}
		catch(NumberFormatException e) {
			System.out.println("Provided string contains letters");
		}
		catch(NullPointerException message) {
			System.out.println("Provided string is null");
		}
		
		// ArrayIndexOutOfBoundsException
		try {
			int a[] = new int[2];
			a[2] = 100;
		}
		catch(Exception e) {
			System.out.println("Array index cannot more than 1");
		}
		finally {
			System.out.println("This is finally block");
		}
		
		
	}

}
