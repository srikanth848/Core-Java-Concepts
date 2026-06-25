package inheritance;

/*
 * Method Overriding is possible only with Inheritance
 * 
 * Rules to be followed:
 * Method/variable names should be same
 * Number of parameters should be same
 * Return type should be same
 * Implementation/body of the method can be different
 *  
 ** cannot override Constructors as they are specific to Class 
 ** Method Overriding is run-time Polymorphism
 *
 */

class Bank {
	
	double roi = 6;
	
	void displayROI() {
		System.out.println("Rate of Interest offered by a Bank is: " + roi);
	}
}

class SBI extends Bank {
	
	/*@Override
	/*void displayROI() {
		System.out.println("Rate of Interest offered by SBI Bank is: " + (roi*1.21));
	}*/
}

class ICICI extends Bank {
	
	@Override
	void displayROI() {
		System.out.println("Rate of Interest offered by ICICI Bank is: " + (roi+3.5));
	}
}

class HDFC extends Bank {
	
	@Override
	void displayROI() {
		System.out.println("Rate of Interest offered by HDFC Bank is: " + (roi+2.75));
	}
}

public class MthodOverriding {
	
	public static void main(String[] args) {
		
		Bank bank = new Bank();
		bank.displayROI();
		
		// Overriding Bank roi method
		SBI sbiBank = new SBI();
		sbiBank.roi *= 1.21;
		sbiBank.displayROI();
		
		// Overriding Bank roi method
		HDFC hdfcBank = new HDFC();
		hdfcBank.displayROI();
		
		// Overriding both Bank roi method and roi variable
		ICICI iciciBank = new ICICI();
		iciciBank.roi = 8;
		iciciBank.displayROI();
		
	    //parent value remains same
		bank.displayROI();
		
	}
	

}
