package inheritance;

/*
 * super Keyword refers to the superclass (Parent class) of the current class
 * 
 * used for 
 * invoking the super-class variables/methods (if variables/methods are overridden in the sub-class)
 * invoking the super-class constructor
 * 
 ** Constructor call must be the first statement in child class constructor
 *
 ** If super-class has a constructor with arguments, then it is mandatory to invoke the super-class constructor from sub-class
 *
 ** If super-class has a constructor with no arguments and it is not explicitly invoked 
 ** then compiler implicitly adds super() as first statement in the sub-class
 *
 */

class Animals {
	
	String name;
	String animalType = "Mammals";
	
	Animals() {
		System.out.println("This is animal category..");
	}
	
	void eat() {
		System.out.println(name + " is eating....");
	}
	
	void makeSound() {
		System.out.println(name + " makes a generic sound");
	}
	
	int num() {
		return 5;
	}
}

class Dog extends Animals {
	
	Dog(String name) {
		this.name = name;
		// invoking super-class variable
		System.out.println(super.animalType);
	}
	
	Dog() {
		// invoking super-class constructor
		super();
		System.out.println("This is Dog Category....");
	}
	
	@Override
	void eat() {
		// invoking super-class method
		super.eat();
	}
	
	@Override
	void makeSound() {
		System.out.println(name + " is barking..");
		super.eat();
	}
	
	int sum(int num) {
		return super.num()+num;
	}
	
}

class Cat extends Dog {
	
	// invoking super-class constructor which is not being invoked explicitly ==> Animal()
	// implicitly super() is added in Dog (String name) constructor
	Cat(String name) {
		// invoking super-class constructor and also passing the argument
		// this is not mandatory as the super-class has another constructor without arguments else this would have been mandatory
		super(name);
		System.out.println("This is Cat Category....");
	}
	
	@Override
	void eat() {
		// // invoking super-class method
		super.eat();
	}
	
	@Override
	void makeSound() {
		System.out.println(name + " is mewomingg....");
	}
	
}

public class SuperKeyword {
	
	public static void main(String args[]) {
		
		Dog dog = new Dog();
		dog.name = "Puppy";
		dog.eat();
		dog.makeSound();
		System.out.println(dog.sum(10));
		
		System.out.println("\n");
		
		Cat cat = new Cat("Pussy");
		cat.eat();
		cat.makeSound();
	}

}

