package wrapperClasses;

/*
 * Wrapper classes are used for converting primitive data types into objects
 * 
 * byte <==> Byte
 * short <==> Short 
 * int <==> Integer
 * long <==> Long
 * float <==> Float
 * double <==> Double
 * char <==> Character
 * boolean <==> Boolean
 * 
 * Collections (like ArrayList and HashMap) can only store objects, not primitive types --> it necessary to convert primitive types into objects
 * 
 * ArrayList<Integer> al = new ArrayList<Integer>() ==> can store integers only in the form of objects
 * 
 */

public class WrapperClasses {
	
	public static void main(String[] args) {
	
	// primitive data types
	int i = 10;
	double d = 23.5;
	char c = 'A';
	boolean b = true;
	
	//System.out.println(i.getClass().getName()); --> cannot use for primitives
	
	// Autoboxing ==> converting primitives to objects
	Integer intObj = i;
	Double doubleObj = d;
	Character charObj = c;
	Boolean boolObj = b;
	
	System.out.println(intObj);
	System.out.println(doubleObj);
	System.out.println(charObj);
	System.out.println(boolObj);
	
	System.out.println(intObj.getClass().getName());
	System.out.println(boolObj.getClass().getName());
	
	// Unboxing ==> converting Objects into primitives
	int intType = intObj;
	double doubleType = doubleObj;
	char charType = charObj;
	boolean boolType = boolObj;
	
	System.out.println(intType);
	System.out.println(doubleType);
	System.out.println(charType);
	System.out.println(boolType);
	
	//System.out.println(intType.getClass().getName()); --> cannot use for primitives
	
	
	}

}
