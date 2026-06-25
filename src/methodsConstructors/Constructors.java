package methodsConstructors;

/*
 * Constructor
 * name always be the class name
 * won't have any return type (not even void)
 * invokes automatically at the time of object creation
 * used for initializing the variable 
 * never returns a value
 * only one constructor is invoked at the time of object creation --> this will decide which constructor to be invoked
 * 
 */

public class Constructors {

	int x, y;
	
	// Default Constructor
	Constructors() {
		x = 10;
		y = 20;
	}
	
	// Parameterized Constructor
	Constructors(int a, int b) {
		x = a;
		y = b;
	}
	
	void sum() {
		System.out.println(x+y);
	}


}
