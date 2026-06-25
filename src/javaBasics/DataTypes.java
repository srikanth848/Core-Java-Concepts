package javaBasics;

public class DataTypes {
	
	/*
	 * Data type represents what kind of data is held by variable => int, double, char...
	 * Data type should be chosen based on the size of the data
	 * 
	 * Types of data types
	 * 
	 * Primitive Data types
	 * byte, short, int, long  --> whole numbers
	 * float, double  --> decimal numbers
	 * char  --> character
	 * boolean  --> true/false
	 * 
	 * byte == 8 bits --> -2^7 - 2^7-1 ==> -128 - 127
	 * short == 2 bytes --> -2^15 - 2^15-1 ==> -32,768 - 32,767
	 * int == 4 bytes --> -2,147,483,648 - 2,147,483,647
	 * long == 8 bytes --> -9,223,372,036,854,775,808 - 9,223,372,036,854,775,807
	 * float == 4 bytes --> upto 7 decimal digits
	 * double == 8 bytes --> upto 15 decimal digits
	 * char == 2 bytes --> 0 - 65,535
	 * boolean == 1 bit
	 * 
	 * Non-Primitive (Derived/Collections) Data types
	 * String  --> Collection of characters
	 * ArrayList
	 * HashMap
	 * HashSet
	 * 
	 ** Primitive data types always starts with lower case letters
	 ** Non=Primitive data types always starts with upper case letters (as they are classes)
	 */
	
	
	public static void main(String[] args) {
		
		//Numbers are accepted only in the respective data type range
		byte b = 127;
		System.out.println(b);
		short s = 2508;
		System.out.println(s);
		int i = 987029;
		System.out.println(i);
		long l = 123456789999999L; // Literal needed at the end of the value if long data type has more than 10 digits
		System.out.println(l);
		
		//Extra decimal digits are getting truncated
		float price = 120.56764664631F; // Literal needed at the end of the value
		System.out.println(price);
		double item_price = 256.897767878676637921;
		System.out.println(item_price);
		
		char grade = 'A';
		System.out.println(grade);
		
		boolean bool = true;
		System.out.println(bool);
		
		String name = "Srikanth";
		System.out.println(name);
		
	}

}
