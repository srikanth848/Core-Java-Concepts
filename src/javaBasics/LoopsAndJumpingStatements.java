package javaBasics;

public class LoopsAndJumpingStatements {
	
	/*
	 * Looping statements are used when a block of code/statements to be executed until a condition is met
	 * 
	 * Different Looping Statements are
	 * while
	 * do while
	 * for
	 * 
	 ** Loop preference
	 * 
	 * for --> if number of iterations are known in advance
	 * while --> if number of iterations are uncertain and loop termination is based on a condition
	 * do while --> if loop has to be executed at least once
	 * 
	 ** Jump Statements are control statements that transfer execution control from one point to another within a program/code
	 * 
	 * Types of Jump Statements
	 * break
	 * continue
	 * 
	 * --> break statement will terminate the current loop (or switch statement)
	 * --> continue statement will skip the current iteration
	 * 
	 * Note: No statements are allowed after break/continue statements
	 * 
	 */
	
	public static void main(String[] args) {
		
		// while loop
		int i = 1;
		while (i <= 10) {
			System.out.print(i + " ");
			i++;
		}
		
		System.out.print("\n");
		
		// do while loop
		int j = 10;
		do {
			if (j % 5 == 0)
				System.out.print(j + " ");
			j++;
		} while (j <= 0);
		
		System.out.print("\n");
		
		// for loop
		for (int x = 1; x <= 10; x++) {
			if (x % 2 == 0)
			System.out.print(x + " ");
		}
		
		System.out.print("\n");
		
		// break
		for (int a = 10; a >= 0; a--) {
			if (a == 7)
				break;
			System.out.print(a + " ");
		}
		
		System.out.print("\n");
		
		
		// continue
		// The below code snippet illustrates how continue statement work with different loops
		/*
		 * while and do while loops are not getting terminated...
		 * once they encounter continue jump statement, the current iteration is skipped and are unable to decrement the variable
		 */
		
		/*
		int m = 15;
		while (m >= 5) {
			if (m == 12 || m == 9 || m == 6)
				continue;
			System.out.println(m);
			m--;
		}
		
		int n = 15;
		do {
			if (n == 12 || n == 9 || n == 6)
				continue;
			System.out.println(n);
			n--;
		} while (n >= 5);
		*/
		
		for (int o = 15; o >= 5; o--) {
			if (o == 12 || o == 9 || o == 6)
				continue;
			System.out.println(o);
		}
		
		
	}

}
