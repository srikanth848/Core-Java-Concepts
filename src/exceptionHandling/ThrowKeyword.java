package exceptionHandling;

/*
 * throw keyword is used for throwing our own exceptions
 * existing exception classes are used with customized message
 */

class Throw {
	
	void m(int num) {
		if (num < 1)
			throw new ArithmeticException("Number should not be less than 1");
		else
			System.out.println(num*num);	
	}
}

public class ThrowKeyword {
	
	public static void main(String args[]) {
		
		Throw th = new Throw();
		
		try {
			th.m(0);
		}
		catch(Exception e) {
			System.out.println(e);
			e.printStackTrace();
			e.getMessage();
		}
	}

}
