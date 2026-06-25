package assignments;

public class Operators {
	
	public static void main(String args[]) {
		
		//Swapping of 2 number
		
		int a = 10, b = 20;
		
		// Using a 3rd variable
		int c;
		System.out.println("Value of a before swapping: " + a);
		System.out.println("Value of b before swapping: " + b);
		c = a; a = b; b = c;
		System.out.println("Value of a after swapping: " + a);
		System.out.println("Value of b before swapping: " + b);
		
		
		int x = 10, y = 20;
		
		// without using any 3rd variable
		System.out.println("Value of x before swapping: " + x);
		System.out.println("Value of y before swapping: " + y);
		
		/*
		 * Can be achieved using addition and subtraction
		 * x = x + y; 
		 * y = x - y;
		 * x = x - y;
		 */
		
		// Can be achieved using multiplication and division
		x = x * y;
		y = x / y;
		x = x / y;
		
		System.out.println("Value of x after swapping: " + x);
		System.out.println("Value of y before swapping: " + y);
		
		System.out.println(8+8/4/2-2);
		
	}

}
