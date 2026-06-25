package polymorphism;

/*
 * Polymorphism --> many forms
 * achieved through method overloading (compile-time polymorphism) and method overriding (run-time polymorphism)
 * 
 * Rules to be followed:
 * Method names should be same
 * Number of parameters should be different
 * Data types of parameters should be different (if number of parameters are same)
 * Order of parameters should be different (if number of parameters are same but are of different data types)
 * 
 ** Overloading determined by method's signature which includes the method name and its arguments
 ** Return type doesn't matter in Overloading 
 */

public class MethodOverloading {
	
	void m(int x) {
		System.out.println(x);
	}
	
	int m(int x, int y) {
		return x+y;
	}
	
	double m(double x, int y) {
		return y+x;
	}
	
	void m(int x, double y) {
		System.out.println(x+y);
	}

}
