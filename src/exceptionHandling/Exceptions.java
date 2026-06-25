package exceptionHandling;

/*
 * Errors --> program related errors
 * 1. Syntax error --> due to syntax (missing of ;, {}, (), spelling mistakes...)
 * 2. Logical error --> due to logic (output is not as expected)
 * 
 * Exception --> an event which terminates the program (due to invalid user input)
 * 
 * Types of Exceptions
 * 
 * Checked Exceptions (Compile-time exception)
 * -identified by Java compiler while writing the code
 * -InterruptedException, FileNotFoundException, IOException...
 * 
 * Unchecked Exceptions (Run-time exceptions)
 * -unidentified by Java compiler and thrown while program running
 * -ArithmaticException, NumberFormatExceptiomn, ArrayIndexOutOfBoundsException, NullPointerException....
 * 
 */

public class Exceptions {

	public static void main(String[] args) {
		
		// Checked Exceptions
		/*
		// FileNotFoundException
		FileInputStream file = new FileInputStream("C:\\File");
		
		// IOException
		file.read();
		
		// InterruptedException
		Thread.sleep(1000);
		*/
		
		// Unchecked Exceptions
		/*
		// ArithmeticException
		System.out.println(100/0);
		
		// NullPointerException
		String s = null;
		System.out.println(s.length());
		
		// NumberFormatException
		String s1 = "Wel";
		System.out.println(Integer.valueOf(s1));
		
		// ArrayIndexOutOfBoundsException
		int a[] = new int[2];
		a[2] = 100;
		*/
		
		
	}
}
