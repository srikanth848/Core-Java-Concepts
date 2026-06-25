package typeCasting;                                                   

/*
 * Rules to be followed for type casting of Object
 * 
 * Class ObjRef = (type casting Class) Object
 *   A     B         		C       	  D
 * 
 * 1. Conversion is valid or not
 * - D and C should have relationship (either Parent to Child or Child to Parent)
 * 
 * 2. Assignment valid or not
 * - C should be either same as A or child of A
 * 
 * 3. Valid instance or not
 * - Underlying object type of D should be either same as C or Child of C
 * 
 ** Casting a reference variable doesn't change the object itself; it only changes how the object is viewed or accessed
 * 
 */

class Animal {
	
	void m1() {
		System.out.println("This is animal clas.... Super Class");
	}
}

class Dog extends Animal {
	
	void m2() {
		System.out.println("This is dog class....Sub Class");
	}
}

class Cat extends Animal {
	
	void m3() {
		System.out.println("This is cat class....Sub Class");
	}
}

public class ObjectTypeCasting {
	
	public static void main(String[] args) {
		
		Animal myAnimal = new Animal();
		myAnimal.m1();
		
		Dog myDog = new Dog();
		myDog.m1();
		myDog.m2();
		
		Cat myCat = new Cat();
		myCat.m1();
		myCat.m3();
		
		// Up-casting --> Object of sub-class cast to its super-class
		// Always allowed as Sub-class object is a super class object
		Animal ad = myDog;
		ad.m1();
		
		Animal ac = myCat;
		ac.m1();
		
		// Down-Casting --> Object of a super-class explicitly cast to its sub-class
		// valid only if the object is actually an instance of that sub-class
		Dog d = (Dog) ad;
		d.m1();
		d.m2();
		
		Cat c = (Cat) ac;
		c.m1();
		c.m3();
		
		/*
		// casting between sub-classes which shares same parent is invalid
		// will throw classCastExcption during run-time
		Dog dc = (Dog) ac; // not an instance of Dog
		Cat cd = (Cat) ad; // not an instance of Cat
		
		// will throw compilation-time error --> as Dog and Cat classes has no inheritance relationship
		Dog dCat = (Dog) myCat; // not an instance of Dog
		Cat cDog = (Cat) myDog; // not an instance of Cat
		
		// casting super-class object to sub-class object --> invalid
		Dog da = (Dog) myAnimal;
		Cat ca = (Cat) myAnimal;
		*/
		
		// Examples
		
		// Rule1 - satisfied (Object is root class of all classes ==> String is sub-class of Object)
		// Rule2 - Satisfied (target object type and casting type are same)
		// Rule3 - satisfied (underlying object type of o is String which is same as String)
		Object o = new String("Akanksha");
		String s = (String) o;
		System.out.println(s);
		System.out.println(o);
		
		/*
		// Rule1 - satisfied (Object is root class of all classes ==> StringBuffer is sub-class of Object)
		// Rule2 - Satisfied (target object type and casting type are same)
		// Rule3 - failed (underlying object type of o is String which is not same as StringBuffer) 
		Object ob = new String("Srikanth");
		StringBuffer sb = (StringBuffer) ob;
		
		// Rule1 - failed (StringBuffer and String are no way related ==> siblings of Object class)
		String s1 = new String("Riyansh");
		StringBuffer sb1 = (StringBuffer) s1;
		
		// Rule1 - satisfied (Object is root class of all classes ==> String is sub-class of Object)
		// Rule2 - failed (target object type and casting type are different and no way related)
		Object ob1 = new String("Srikanth");
		StringBuffer sb2 = (String) ob1;
		*/
		
	}

}
