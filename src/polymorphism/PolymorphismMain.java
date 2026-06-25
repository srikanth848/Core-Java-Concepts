package polymorphism;

/*
 * main method also can be overloaded similar to other methods
 ** But JVM specifically looks for the main method with exact signature "public static void main(String[] args)" to start the program
 ** public => main method can be accessed at project level
 ** static => JVM can access without any object creation
 ** void ==> main method won't return anything
 ** String args[] => any kind of data can be passed as a String argument
 *
 ** Arguments can be passed for main method as well but the class has to be run as "Run Configurations..."
 */

public class PolymorphismMain {
	
	void main (char c) {
		System.out.println(c);
	}
	
	public static void main(String s) {
		System.out.println(s);
	}
	
	
	// Always JVM looks for this main method to start the program
	public static void main(String args[]) {
		
		MethodOverloading mo = new MethodOverloading();
		
		mo.m(5);
		System.out.println(mo.m(3,4));
		System.out.println(mo.m(5.5,6));
		mo.m(10,1.2);
		
		
		ConstructorOverloading co = new ConstructorOverloading();
		System.out.println(co.volume());
		
		ConstructorOverloading co1 = new ConstructorOverloading(5);
		System.out.println(co1.volume());
		
		ConstructorOverloading co2 = new ConstructorOverloading(3.5,2);
		System.out.println(co2.volume());
		
		ConstructorOverloading co3 = new ConstructorOverloading(3,4,5);
		System.out.println(co3.volume());
		
		PolymorphismMain pm = new PolymorphismMain();
		
		pm.main('A');
		main("Srikanth");
		
		// passing arguments through "Run Configurations..."
		for (String s:args) {
			System.out.println(s);
		}
				
	}
	

}
