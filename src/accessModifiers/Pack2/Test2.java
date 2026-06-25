package accessModifiers.Pack2;

import accessModifiers.Pack1.Test1;

// Test class is not accessible/unable to import outside the package --> default class
//import accessModifiers.Pack1.Test;

public class Test2 extends Test1 {
	
	public static void main(String[] args) {
		
		Test2 t = new Test2();
		
		// protected variables and methods are accessible outside the package through inheritance
		System.out.println(t.b);
		t.protectedMethod();
		
		// default variables and methods are not accessible outside the package even if the class is inherited
		//System.out.println(t.a);
		//t.defaultMethod();
		
	}

}

class Test3 {
	
	public static void main(String args[]) {
		
		Test1 t = new Test1();
		
		// default variables and methods are not accessible outside the package
		//System.out.println(t.a);
		//t.defaultMethod();
		
		// public variables and methods are accessible outside the package
		System.out.println(t.y);
		t.publicMethod();
		
		// protected variables and methods are not accessible outside the package
		//System.out.println(t.b);
		//t.protectedMethod();
		
	}
}
