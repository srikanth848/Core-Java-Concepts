package wrapperClasses;

/*
 * valueOf() --> generic method for data types conversion
 * 
 * String to Primitives (except char)
 * Byte.valueOf(String)
 * Short.valueOf(String)
 * Integer.valueOf(String)
 * Long.valueOf(String)
 * Float.valueOf(String)
 * Double.valueOf(String)
 * Boolean.valueOf(String)
 * 
 * Primitives to String
 * String.valueOf(Primitive)
 * 
 */

class DataConversions {
	
	public static void main(String args[]) {
		
		// String --> int, double
		
		
		String s1 = "120";
		System.out.println(s1+5); // concatenation
		
		// parseInt(), parseDouble --> methods used for converting Strings into primitives
		System.out.println(Integer.parseInt(s1)+5);
		System.out.println(Double.parseDouble(s1)*5);
		
		// valueOf() --> method used for converting Strings into primitives
		System.out.println(Integer.valueOf(s1)+5);
		System.out.println(Double.valueOf(s1)*10);
		
		
		// String --> boolean
		// if String value is "true" or "True" ==> converted to true
		// For any other values ==> converted to false
		
		String s2 = "True";
		String s3 = "Srikanth";
		System.out.println(s2);
		System.out.println(s3);
		
		System.out.println(Boolean.parseBoolean(s2));
		System.out.println(Boolean.valueOf(s3));
		
		
		// String --> char ==> not possible
		// by definition, String is sequence of characters
		
		// int, double, char, boolean ---> String
		int x = 10;
		double db = 123.90;
		char ch = 'A';
		boolean bl = false;
		
		// valueOf() --> overloaded method in String Class for converting primitives to Strings
		System.out.println(String.valueOf(x));
		System.out.println(String.valueOf(db));
		System.out.println(String.valueOf(ch));
		System.out.println(String.valueOf(bl));
		
		//toString() --> method used for converting primitives to Strings
		System.out.println(Integer.toString(x));
		System.out.println(Double.toString(db));
		System.out.println(Character.toString(ch));
		System.out.println(Boolean.toString(bl));
		
		
	}

}
