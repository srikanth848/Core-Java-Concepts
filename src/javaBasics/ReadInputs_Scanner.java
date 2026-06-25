package javaBasics;

import java.util.Scanner;

/*
 * Reading Inputs using Scanner class
 * - Scanner class is part of java.util package.
 * - It is used to read input from various sources, including user input from the console.
 * 
 * next() 
 * - for single words without spaces
 * 
 * nextLine()
 * - for strings that may contain spaces.
 * 
 ** when mixing next(), nextInt(), nextDouble(), etc., with nextLine()
 *  - The next() methods only consume the token (value) itself, not the newline character at the end of the line.
 *  - The subsequent call to nextLine() will consume this remaining newline character immediately, skipping the intended input. 
 *  - To fix this, you can add an extra scanner.nextLine() call after the next() method to clear the buffer.
 * 
 * Writing Outputs using System.out
 * - System is a predefined class in java.lang package.
 * - out is a static member of PrintStream class in System class.
 * - System.out is an instance of PrintStream class, which provides methods to print data to the console.
 * 
 * Output Methods:
 * Printing output to the console can be done using
 *  println()
 *  - prints the output and moves the cursor to the next line.
 *  
 *  print()
 *  - prints the output but keeps the cursor on the same line.
 *  
 *  printf()
 *  - allows formatted output using format specifiers.
 *  
 ** Format Specifiers:
 *  - %s : String
 *  - %d : Integer
 *  - %f : Floating-point number
 *  - %.nf : Floating-point number with n decimal places
 *  - %c : Character
 *  - %b : Boolean
 *  - %% : Literal percent sign
 *  - %n : New line
 *
 *  Example:
 *  System.out.printf("Name: %s, Age: %d, GPA: %.2f%%", name, age, gpa);
 *  This will print the name, age, and GPA with 2 decimal places followed by a percent sign.
 *  
 ** Note:
 *  - Always ensure that the number and types of arguments match the format specifiers in the format string to avoid runtime errors.
 *  
 * Advance formatting options
 * - You can specify width, alignment, and padding for formatted output.
 * - For example, %10s will right-align a string in a field of width 10, while %-10s will left-align it.
 * - You can also use 0-padding for numbers, e.g., %05d will pad an integer with leading zeros to ensure it is at least 5 digits wide.
 * - Precision can be specified for floating-point numbers, e.g., %.3f will format a floating-point number to 3 decimal places.
 * - Precision can also be used with strings to limit the number of characters displayed, e.g., %.5s will display only the first 5 characters of a string.
 * - Combining width and precision for Strings, e.g., %10.5s will right-align the first 5 characters of a string in a field of width 10.
 *  
 */

public class ReadInputs_Scanner {
	
	public static void main(String args[]) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter a num: ");
		int num = sc.nextInt();
		System.out.println("Entered num is: " + num);
		
		System.out.print("Enter a decimal num: ");
		double dec = sc.nextDouble();
		System.out.println("Entered decimal number is: " + dec);
		
		System.out.print("isTrue: ");
		boolean true_false = sc.nextBoolean();
		System.out.println("True or False: " + true_false);
		
		System.out.print("Enter your name: ");
		String name = sc.next();
		System.out.println("Entered name is: " + name);
		
		sc.nextLine(); // to consume the newline character left by next()
		
		System.out.print("Enter Sentence: ");
		String sentence = sc.nextLine();
		System.out.println("Entered sentence is: " + sentence);
		
		sc.close();
		
		
		System.out.println("Srikanth is doing good");
		
		System.out.print("This is printed in the next line\n");
		
		System.out.printf("Name: %s, Age: %d, GPA: %.2f%% %n", "Srikanth", 25, 88.567);
		
		System.out.printf("String: %-10.5s, Num: %05d%n", "HelloWorld", 24);
	}

}
