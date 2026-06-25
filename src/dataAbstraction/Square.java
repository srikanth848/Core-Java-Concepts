package dataAbstraction;

/*
 * class can implement multiple interfaces
 * class can also extend another class and implement interfaces (hybrid inheritance)
 * ==> class C1 extends C2 implements I1, I2, I3
 * 
 */

public class Square implements ShapeInterface, ShapesProperties {
	
	double side;
	
	Square() {
		System.out.println("This is implementation class...");
	}
	
	Square(double side) {
		this.side = side;
	}
	
	@Override
	public double area() {
		return (side*side);
	}

	@Override
	public double volume() {
		return (side*side*side);
	}

	@Override
	public double perimeter() {
		return 4*side;
	}
	
	public int dr() {
		return 5;
	}
	
	public static void main(String args[]) {
		
		// object reference created for interface
		// only ShapeInterface variable and methods are accessible
		ShapeInterface si = new Square();
		
		// static variable and method are accessed through class/interface directly
		System.out.println(ShapeInterface.r);
		ShapeInterface.m2();
		
		// default method accessed using interface object reference
		si.m3();
		
		
		ShapesProperties sp = new Square(5);
		
		// all methods are accessible except m2() static method using ShapesProperties interface and Square class
		
		System.out.println(sp.area());
		System.out.println(sp.volume());
		System.out.println(sp.perimeter());
		sp.m3();
		
		// static variable is accessible using ShapesProperties interface
		System.out.println(ShapesProperties.r);
		
		
		Square s = new Square(10);
		System.out.println(s.side);
		s.side = 20;
		System.out.println(s.side);
		System.out.println(s.area());
		System.out.println(s.perimeter());
		System.out.println(s.volume());
		s.m3();
		
		// static variable is accessible using Square class
		System.out.println(Square.r);
		
		
		
	}

}
