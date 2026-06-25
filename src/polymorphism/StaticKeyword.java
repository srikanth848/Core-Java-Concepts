package polymorphism;

import java.util.Scanner;

/*
 * static keyword is a non-access modifier used for memory management 
 * applicable for both variables and methods
 * 
 * static variable/method ==> they belong to the class itself rather than to any specific instance of the class
 * 
 ** static methods can access static stuff directly (without object creation or using class name)
 ** static methods can access non-static stuff only through object
 ** non-static methods can access both static and non-static stuff directly
 *
 */

public class StaticKeyword {
	
	static int B;
	static int H;
	static boolean flag;
	
	static {
		Scanner sc = new Scanner(System.in);
		B = sc.nextInt();
		H = sc.nextInt();
		if (B > 0 && H > 0) {
			flag = true;
		} else {
			flag = false;
			System.out.println("java.lang.Exception: Breadth and height must be positive");
		}
		sc.close();
	}
	
	int x = 10;
	static int y = 20;
	
	void m1() {
		System.out.println("This is non static method..");
	}
	
	static void m2() {
		System.out.println("I'm static method, I cannot access non-static methods and varibles...");
		//m1();
		//System.out.println(x);
		System.out.println(y);
	}
	
	void m3() {
		System.out.println("I'm non static method, I can access both static and non-static methods and varibles...");
		m1();
		m2();
		System.out.println(x);
		System.out.println(y);
	}
	
	public static void main(String args[]) {
		
		StaticKeyword skw = new StaticKeyword();
		
		// static variable and method are accessible without object created
		System.out.println(y);
		m2();
		
		// non-static variable and method are accessible only through object
		System.out.println(skw.x);
		skw.m1();
		skw.m3();
		
		if (flag) {
			int area = B * H;
			System.out.print(area);
		}
		
	}

}

class AnotherClass {
	
	public static void main(String args[]) {
		
		// static variables and methods can be accessed using class name, if trying to access from any other class
		System.out.println(StaticKeyword.y);
		StaticKeyword.m2();
		
		// non-static variable and method are accessible only through object always
		StaticKeyword skw = new StaticKeyword();
		System.out.println(skw.x);
		skw.m1();
		skw.m3();
	}
}

// When we have 2 classes in a single file, only one class can be public and the file name should match the public class name
// When we have 1 main method in public class and another main method in non-public class in a single file, 
// then by default public class main method will be executed



