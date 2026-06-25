package classObjects;

/*
 * this keyword is used for referring the current instance or object
 */

public class ThisKeyword {
	
	int x, y;	
	
	void setValues1(int x, int y) {
		x = x;
		y = y;
	}
	
	void setValues2(int x, int y) {
		this.x = x;
		this.y = y;
	}
	
	void displayValues() {
		System.out.println("Value of x: " + x);
		System.out.println("Value of y: " + y);
	}
	
	
	public static void main(String args[]) {
		
		ThisKeyword tkw = new ThisKeyword();
		
		// when class variables and local variables are same, method/constructor cannot differentiate them
		// hence, x, y are set to default values (Zeros)
		tkw.setValues1(10, 20);
		tkw.displayValues();
		
		// this keyword is used for differentiating the class variables from local variables though both are same
		tkw.setValues2(10, 20);
		tkw.displayValues();
	}

}
