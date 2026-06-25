package polymorphism;

/*
 * Same rules apply for Constructor overloading 
 */

public class ConstructorOverloading {
	
	double length, width, height;
	
	ConstructorOverloading() {
		this.length = this.width = this.height = 0;
	}
	
	ConstructorOverloading(double x) {
		this.length = this.width = this.height = x;
	}
	
	ConstructorOverloading(double x, double y) {
		this.length = x;
		this.width = y;
		this.height = 1;
	}
	
	ConstructorOverloading(double x, double y, double z) {
		this.length = x;
		this.width = y;
		this.height = z;
	}
	
	double volume() {
		return length*width*height;
	}

}
