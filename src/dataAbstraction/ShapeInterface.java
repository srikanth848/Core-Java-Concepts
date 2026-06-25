package dataAbstraction;

/*
 * Abstraction is hiding the implementation details and showing only the essential features
 * 
 * Abstraction achieved through abstract classes and interfaces
 * 
 * these act as blueprints for the implementation classes
 * 
 * interface
 * defined using interface keyword
 * all variables are implicitly public, final and static
 * contains unimplemented methods
 * default methods and static methods are allowed in Java8 and above versions
 * private methods are allowed in Java9 and above versions
 * all methods are implicitly public (need not explicitly specify public access modifier)
 * cannot have constructor
 * 
 ** multiple inheritance is achieved through interface
 ** interface is always implemented by class
 ** interface can be extended to another interface or interfaces
 ** interface instantiation is not possible 
 ** Object reference can be created for the interface
 *
 * 
 * Based on the requirements, developers will know what to develop
 * Based on the design document, they will know how to develop
 * interfaces will be created in the initial phase ==> requirements based 
 * interfaces will be implemented using the classes ==> design document based
 *
 ** Interfaces are preferred in the initial phase of development
 * 
 ** 100% abstraction is achieved through interface
 * 
 */

interface ShapeInterface {
	
	// public static final variable
	int r = 10;
	
	// private method
	private void m1() {
		System.out.println("This is private method in shape......");
	}
	
	// public default method
	default void m3() {
		System.out.println("This is default method in shape....");
		m1();
	}
	
	// public static method
	static void m2() {
		System.out.println("This is static method in shape......");
	}
	
}

interface Cr {
	int dr();
}

interface ShapesProperties extends ShapeInterface, Cr {
	
	// public abstract methods
	double area();
	double volume();
	double perimeter();

}

