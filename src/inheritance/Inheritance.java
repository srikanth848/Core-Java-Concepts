package inheritance;

/*
 * Inheritance is acquiring all the properties and behaviors of a Parent object by its child objects
 * 
 * Types of inheritance
 * --------------------
 * 
 * 1. Single Inheritance 
 * 	  (Parent ---> Child)
 * 
 * 2. Multi-Level Inheritance 
 *    (Parent --> Child1 --> Child2 --> Child3 -->.....)
 *    
 * 3. Hierarchy Inheritance 
 *    (Child1 --> Parent <-- Child2)
 *    
 * 4. Multiple Inheritance 
 *    (Parent1 --> Child <-- Parent2)
 * 
 * extends Keyword used for inheriting the properties and behaviors of the super class
 * 
 * Code reusability achieved through Inheritance
 * 
 *** Multiple Inheritance cannot be achieved through classes due to "diamond problem"
 *** Diamond Problem is an ambiguity issue that arises when a class inherits from two classes that have a common ancestor (Object class)
 *** Object class is the root class of all classes
 *** extends keyword doesn't support multiple classes at a time
 *
 */

// Parent/Super/Base class
class Parent {
	
	int x = 10;
	
	void display() {
		System.out.println("I'm from parent class...");
	}
}

// child/sub/derived class
class Child1 extends Parent {
	
	int y = 20;
	
	void show() {
		System.out.println("I'm from child1 class....");
	}
}


class Child2 extends Child1 {
	
	int z = 30;
	
	void print() {
		System.out.println("I'm from child2 class....");
	}
}

class Child3 extends Parent {
	
	int a = 40;
	
	void present() {
		System.out.println("I'm from child3 class.....");
	}
}

public class Inheritance {
	
	public static void main(String args[]) {
		
		Child2 c2 = new Child2();
		
		// this shows the Multi-level inheritance
		// Child2 --> Child1 --> Parent
		c2.print();
		c2.show();
		c2.display();
		c2.x = 40;
		System.out.println(c2.x);
		
		Child1 c1 = new Child1();
		
		// this shows the Single Inheritance
		// Child1 --> Parent
		c1.show();
		c1.display();
		System.out.println(c1.x);
		
		Child3 c3 = new Child3();
		
		// this shows the Hierarchy Inheritance
		// Child3 --> Parent <-- Child1
		c3.present();
		c3.display();
		
	}

}
