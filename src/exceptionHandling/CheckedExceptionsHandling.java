package exceptionHandling;

import java.io.FileInputStream;
import java.io.IOException;

/*
 * Checked Exceptions are handled using
 * 1. try {} catch() {} blocks
 * 2. throws keyword
 *
 ** IOException is super-class of FileNotFoundException
 */

public class CheckedExceptionsHandling {
	
	public static void main(String[] args) throws IOException {
	
		// FileNotFoundException
		FileInputStream file = new FileInputStream("C:\\Users\\DELL\\Documents\\file.txt");
		
		
		// IOException
		System.out.println(file.read()); // returning ASCII value of first letter
				
		// InterruptedException
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
	}

}
