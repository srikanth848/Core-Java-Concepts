package dataAbstraction;

/*
 * abstract class 
 * defined using abstract keyword
 * can have any kind of variables and methods (implemented/unimplemented)
 * can have constructor
 * 
 ** abstract class can extend another abstract class
 ** only one abstract class is extended (similar to the class)
 ** Abstract class instantiation is not possible
 ** Object reference can be created for the abstract class
 */



public abstract class AbstractClass {
	
	int x = 10;
	
	AbstractClass() {
		System.out.println("This is Abstract class constructor...");
	}
	
	void m1() {
		System.out.println("This method is from abstract class.....");
	}
	
	// abstract method
	abstract void m2();
	
}

class AC extends AbstractClass {

	@Override
	void m2() {
		System.out.println("This is implementation of abstract method....");
	}
	
	void m3() {
		System.out.println("This is sub class method....");
	}

}



