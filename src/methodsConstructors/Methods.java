package methodsConstructors;

/*
 * Method
 * name can be anything
 * always have a return type
 * invoked explicitly through object
 * used for logic building
 * may or may not return value
 * multiple methods can be invoked with single object
 *
 */

public class Methods {
	
	// Method with no parameters and no return value
	void m1() {
		System.out.println("Hello.. This is method1");
	}
	
	
	// Method with no parameters but with return value
	String m2_string() {
		return ("Hey, This is method2");
	}
	
	int m2_int() {
		return 5*5;
	}
	
	
	// Method with parameters but no return value
	void m3_singlePara(String name) {
		System.out.println("Helloo " + name + ", This is method3");
	}
	
	void m3_multiPara(int age, double salary, char grade, String name) {
		System.out.println("Hi.. I'm "+name+" I've obtained "+grade+" grade in my graduation and got a Job with "+salary+" salary. Now my age is "+age);
	}
	
	
	// Method with parameters and returns value
	int m4_add(int a, int b) {
		return a+b;
	}
	
	char m4_grade(int a) {
		char grade = 0;
		if (a > 0 && a < 35)
			grade = 'D';
		else if (a > 35 && a < 60)
			grade = 'C';
		else if (a > 60 && a < 90)
			grade = 'B';
		else if (a > 90 && a <= 100)
			grade = 'A';
		return grade;
	}
	
	// method can also have class name
	void Methods() {
		System.out.println("Srikanth");
	}

}