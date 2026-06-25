package javaBasics;

import java.util.Arrays;

public class Strings {
	
	/*
	 * String is derived data type
	 * String is an object which represents a sequence of characters
	 * 
	 * 1. String.length() --> returns length of the string
	 * 
	 * 2. String1.concat(String2).concat(String3).... -->  returns concatenated string of all the strings
	 * 
	 * 3. String.trim() --> returns string by removing left and right spaces
	 * 
	 * 4. String.charAt(index) --> returns a character from string based on the index provided
	 * 
	 * 5. String.indexOf("char") --> returns index of the character in String (if not found returns -1)
	 * 
	 * 6. String.toCharArray() --> returns a char array
	 * 
	 * 5. String1.contains(String2) --> returns a boolean value by comparing (case sensitive) String1 with String2
	 * 
	 * 6. String1.equals(String2) --> returns a boolean value by comparing (case sensitive) String1 and String2
	 * 
	 * 7. String1.equalsIgnoreCase(String2) --> returns a boolean value by comparing (case insensitive) String1 and String2
	 * 
	 * 8. String.replace(target charSequence, replacement charSequence) --> returns a string where target charSequence replaced with replacement charSequence
	 * 
	 **   String.replaceFirst(target charSequence, replacement charSequence) --> only the first occurrence will be replaced
	 *
	 * 9. String.substring(index1, index2) --> returns a sub string based on the indices provided
	 * 
	 * 10. String.toUpperCase() --> returns a string in upper case letters
	 * 
	 * 11. String.toLowerCase() --> returns a string in lower case letters
	 * 
	 * 12. String.split("delimiter") --> returns a single dimensional array with string which are separated by delimiter
	 * 								 --> *, ., %, &, ^, () cannot be used as delimiters
	 * 
	 * 
	 ** String, StringBuffer, StringBuilder are predefined classes in java.lang.* package
	 * 
	 ** String Class has no built-in method to reverse a string
	 ** StringBuffer and StringBuilder are two different classes which has built-in method for reversing a string --> String.reverse()
	 *
	 ** Strings are Immutable --> original string cannot be modified
	 ** StringBuffers and StringBuilders are mutable --> original string can be modified
	 *
	 ** StringBuffer is thread safe (gives access to only one thread at a time) --> hence, it is slow
	 ** StringBuilder is not thread safe (gives access to multiple threads at a time) --> hence, it is faster
	 *
	 ** == --> used to compare objects
	 ** equals --> used to compare values of the objects
	 *
	 * length --> is a keyword used for getting array length
	 * length() --> is a method available in String Class, used for getting string length/size
	 * 
	 */
	
	public static void main(String[] args) {
		
		String s1 = new String("Welcome ");
		String s2 = "to Java ", s3 = "Selenium Automation";
		
		System.out.println(s1.length());
		System.out.println("Srikanth".length());
		
		System.out.println(s1.concat(s2).concat(s3));
		System.out.println("Srikanth".concat(" Learning Java"));
		
		System.out.println(s1.trim());
		System.out.println("   Srikanth    ".trim());
		
		System.out.println(s3.charAt(9));
		System.out.println("Srikanth".charAt(0));
		
		System.out.println(s3.indexOf("A"));
		System.out.println(s2.indexOf("Java"));
		
		System.out.println(Arrays.toString(s1.trim().toCharArray()));
		
		System.out.println(s2.contains("Java"));
		System.out.println(s3.contains("s"));
		
		System.out.println(s1.equals("Welcome"));
		System.out.println(s1.equals("welcome "));
		
		System.out.println(s1.equalsIgnoreCase("welcome "));
		
		System.out.println(s1.replace('m', 'n'));
		System.out.println(s2.replace("Java","Ruby").replace("Ruby","Python"));
		
		System.out.println(s2.substring(3));
		System.out.println(s3.substring(0, 8));
		
		System.out.println("Srikanth".toUpperCase());
		System.out.println(s3.toLowerCase());
		
		String arr[] = s3.split(" ");
		System.out.println(arr[0]);
		System.out.println(arr[1]);
		System.out.println(Arrays.toString(arr));
		
		
		// comparison of strings
		String str1 = "abc", str2 = "abc";  // --> str1 and str2 variables pointing to the same object "abc"
		String str3 = new String("abc"); // --> str3 pointing to a new object "abc"
		String str4 = new String("abc"); // --> str4 pointing to a new object "abc"
		String str5 = str3; // --> str5 pointing to the object pointed by str3
		String str6 = str1; // --> str6 pointing to the object pointed by str1 and str2
		System.out.println("Pointing to the same object. Hence " + (str1 == str2));
		System.out.println("Values are same: " + (str1.equals(str2)));
		System.out.println("Pointing to two different objects. Hence " + (str1 == str3));
		System.out.println("Values are same: " + (str1.equals(str3)));
		System.out.println("Pointing to two different objects. Hence " + (str3 == str4));
		System.out.println("Values are same: " + (str3.equals(str4)));
		System.out.println("Pointing to the same object. Hence " + (str3 == str5));
		System.out.println("Values are same: " + (str3.equals(str5)));
		System.out.println("Pointing to the same object. Hence " + (str1 == str6));
		System.out.println("Values are same: " + (str1.equals(str6)));
		
		
		// Strings are Immutable
		String str8 = new String(" Srikanth ");
		System.out.println(str8.concat(" is a good boy"));
		System.out.println(str8.trim());
		System.out.println(str8.replace(" ", "$"));
		System.out.println(str8); // the above operations have not affected the original string
		
		//StringBuffers and StringBuilders are mutable
		
		//StringBuffer
		StringBuffer str_buf = new StringBuffer(" Srikanth ");
		System.out.println(str_buf.append("Tiggy"));
		System.out.println(str_buf.reverse());
		System.out.println(str_buf); // the original string got modified with the above operations
		
		//StringBuilder
		StringBuilder str_buld = new StringBuilder(" Srikanth ");
		System.out.println(str_buld.append("Tiggy"));
		System.out.println(str_buld.insert(0, "Tiggy"));
		System.out.println(str_buld); // the original string got modified with the above operations
		
		
		
	}

}
