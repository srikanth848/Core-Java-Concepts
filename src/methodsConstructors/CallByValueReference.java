package methodsConstructors;

public class CallByValueReference {
	
	public static void main(String[] args) {
	
		int x = 10;
	
		Test t = new Test();
		
		System.out.println("Actual value of x: " + x);
		System.out.println("Actual value of num: " + t.num);
		
		// call by value ==> Primitive data types are passed as arguments
		// this doesn't change the actual value
		t.m1(x);
		System.out.println("Values of x after call by value: " + x);
		
		// call by reference ==> Objects/Derived data types are passed as arguments
		// this modifies the actual value
		t.m2(t);
		System.out.println("Value of num after call by reference: " + t.num);		
		
	}

}
