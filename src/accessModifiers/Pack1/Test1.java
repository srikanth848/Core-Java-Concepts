package accessModifiers.Pack1;

public class Test1 {
	
	
	// private --> can be accessed within the class only
	private int x = 100;
	
	private void privateMethod() {
		System.out.println("This is private method....");
	}
	
	
	// implicitly default --> can be accessed within the package only
	int a = 300;
		
	void defaultMethod() {
		System.out.println("This is default method....");
	}
	
	
	// protected --> can be accessed within the package and outside of the package (only when inherited)
	protected int b = 400;
	
	protected void protectedMethod() {
		System.out.println("This is protected method....");
	}
	
	
	// public --> can be accessed within the project
	public int y = 200;
	
	public void publicMethod(){
		System.out.println("This is public method....");	
	}
	
	
	public static void main(String args[]) {
		
		Test1 t = new Test1();
		
		// private, protected, default & public variables and methods are accessible within the class
		System.out.println(t.x);
		t.privateMethod();
		
		System.out.println(t.b);
		t.protectedMethod();
		
		System.out.println(t.a);
		t.defaultMethod();
		
		System.out.println(t.y);
		t.publicMethod();
	}
	
}

class Test {
	
	public static void main(String args[]) {
		
		Test1 t = new Test1();
		
		// private variables and methods are not accessible outside the class
		//t.x;
		//t.privateMethod();
		
		// protected variables and methods are accessible outside the class
		System.out.println(t.b);
		t.protectedMethod();
		
		// default variables and methods are accessible outside the class
		System.out.println(t.a);
		t.defaultMethod();
		
		// public variables and methods are accessible outside the class
		System.out.println(t.y);
		t.publicMethod();
		
	}
}
