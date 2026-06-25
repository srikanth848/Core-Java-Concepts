package inheritance;

/*
 * final keyword can be used with variable, method and class
 * 
 * if final keyword is used with
 * variable ==> value cannot be modified (treated as constant)
 * method ==> method cannot be overridden (final implementation)
 * class ==> class cannot be extended
 * 
 */

class A {
	
	final int x = 10;
	
	final void m1() {
		System.out.println("final method....");
	}
	
	void m1(int a) {
		
	}
}

final class B extends A {
	
	/*
	B(int y) {
		this.x = y;  // x variable cannot be assigned with any new value
	}
	
	void m1() {   // m1 method cannot overridden
		
	}
	*/
	
	@Override
	void m1(int a) {
		
	}
}

/*
public class FinalKeyword extends B {  // class B cannot be extended
	
}
*/
