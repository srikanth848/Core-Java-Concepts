package javaBasics;

public class Operators {
	
	/*
	 * Operator is a symbol which performs operation => +, -, >, =, ==......
	 * Operation is done between operands => a + b, x*y/z.....
	 * 
	 * Types of operators
	 * 
	 * Arithmetic Operators --> +, -, *, /, %
	 * Relational Operators --> >, >=, <, <=, !=, ==
	 * Logical Operators --> &&, ||, !
	 * Increment and Decrement Operators --> ++, --
	 * Bitwise Operators --> &, |, ^, ~
	 * Shift Operators --> <<, >>, >>>
	 * Assignment Operators --> =, +=, -=, *=, /=, %=, &=. |=, ^=, >>=, <<=, >>>=
	 * Ternary Operator --> ?:
	 * 
	 * Unary Operators ==> requires only one operand for performing operation
	 * Increment and Decrement Operators (++, --), Logical Not (!) operator, Unary Minus (-), Unary Plus (+), Bitwise Complement (~) operator
	 * 
	 * Binary Operators ==> requires two operands for performing operation
	 * Arithmetic Operators, Relational Operators, Logical Operators (except ! operator), Bitwise Operators (except ~ operator), Assignment operators
	 * 
	 * Ternary Operator ==> requires three operands for performing operation
	 * Conditional Operator (?:)
	 */
	public static void main(String args[]) {
		
		int a = 21, b = 2;
		System.out.println("Addition: " + (a + b));
		System.out.println("Substration: " + (a - b)); 
		System.out.println("Multiplication: " + (a * b));
		System.out.println("Division: " + (a / b));  // returns quotient
		System.out.println("Modulo Division: " + (a % b));  // returns reminder
		
		
		// Relational or Comparison Operators always return a boolean value
		System.out.println("Greater than: " + (a > b));
		System.out.println("Greater than or Equal to: " + (a >= b));
		System.out.println("Lesser than: " + (a < b));
		System.out.println("Lesser than or Equal to: " + (a <= b));
		System.out.println("Not Equal to: " + (a != b));
		System.out.println("Equal to: " + (a == b));
		
		
		boolean t, f;
		t = a < b; //true 
		f = a > b; //false
		// Logical Operators work with boolean values
		// Logical Operators always return a boolean value
		System.out.println("AND: " + (t && f));
		System.out.println("OR: " + (t || f));
		System.out.println("NOT: " + (!f));
		
		
		// Pre-Increment --> ++i
		// value of i increments before the assignment
		int i = 10;
		System.out.println("Initial value of i: " + i);
		int res_i = ++i;
		System.out.println("Value of i after pre-increment: " + i);
		System.out.println("Value of result: " + res_i);
		System.out.println("Are i and res_i same ?? " + (i == res_i));
		
		// Post-Increment --> j++
		// value of j increments after the assignment
		int j = 10;
		System.out.println("Initial value of j:" + j);
		int res_j = j++;
		System.out.println("Value of j after post-increment: " + j);
		System.out.println("Value of result: " + res_j);
		System.out.println("Are j and res_j same ?? " + (j == res_j));
		
		// The result of post-increment and pre-increment differs only during the assignment
		System.out.println("Are i and j same ?? " + (i == j));
	
		// Pre-Decrement --> --m
		// value of m decrements before the assignment
		int m = 20;
		System.out.println("Initial value of m: " + m);
		int res_m = --m;
		System.out.println("Value of m after pre-decrement: " + m);
		System.out.println("Value of result: " + res_m);
		System.out.println("Are m and res_m same ?? " + (m == res_m));
		
		// Post-Decrement --> n--
		// value of n decrements after the assignment
		int n = 20;
		System.out.println("Initial value of n:" + n);
		int res_n = n--;
		System.out.println("Value of n after post-decrement: " + n);
		System.out.println("Value of result: " + res_n);
		System.out.println("Are n and res_n same ?? " + (n == res_n));
		
		// The result of post-decrement and pre-decrement differs only during the assignment
		System.out.println("Are m and n same ?? " + (m == n));
		
		
		// Bitwise operators will convert the given numbers into bits (0's and 1's) and operate bit wise
		int x, y;
		x = 4; // 0100
		y = 8; // 1000
		System.out.println("Bitwise AND: " + (x & y)); // 0000 --> 0
		System.out.println("Bitwise OR: " + (x | y)); // 1100 --> 12
		System.out.println("Bitwise XOR: " + (x ^ y)); // 1100 --> 12
		//** Bitwise complement of any integer 'N' is -(N+1)
		/*
		 * 4 --> 0100
		 * ~4 --> 1011 ==> -5
		 * 
		 * 5 --> 0101
		 * For getting negative value of 5, we have to perform 2's complement of 5
		 * 1's complement of 5 --> 1010
		 * 2's complement of 5 --> 1010 + 1 ===> 1011
		 */
		System.out.println("Bitwise Complement: " + (~x)); // 1011 --> -5
		
		// Left shift
		System.out.println("Bitwise Left shift: " + (x << y)); // 0100 0000 0000 --> 2**10 ==> 1024
		System.out.println("Bitwise Left shift: " + (x << 2)); // 0100 00 --> 2**4 ==> 16
		
		// Signed Right shift --> Positive integers
		// As we right shift we add 0
		System.out.println("Bitwise Right shift: " + (x >> y)); // 0000 0000 --> 0
		System.out.println("Bitwise Right shift: " + (x >> 1)); // 0010 --> 2**1 ==> 2
		
		// Signed Right Shift --> Negative Integers
		// As we right shift we add 1 (signed bit)
		System.out.println("Bitwise Right shift: " + ((-x) >> y)); // 1111 1111 ==> -1
		System.out.println("Bitwise Right shift: " + ((-x) >> 1)); // 1110 ==> -2
		
		// Unsigned Right shift
		System.out.println("Bitwise Right shift: " + (x >>> y)); // 0000 0000 --> 0
		System.out.println("Bitwise Right shift: " + ((-x) >>> y)); // 11111111 11111111 11111111 ==> 16777215
		/*
		 * -x >> y ==> 4 bytes --> 11111111 11111111 11111111 11111111 == -1 (signed right shift)
		 * -x >>> y ==> 3 bytes --> 00000000 11111111 11111111 11111111 == 16777215 (unsigned right shift)
		 */
		System.out.println("Bitwise Right shift: " + ((-x) >>> 1)); // 01111111 11111111 11111111 11111111 ==> 2147483646
		
		
		// Short hand or compound assignment operators
		int p = 25, q = 3;
		p += q; // p = p + q
		System.out.println(p);
		p -= q; // p = p - q
		System.out.println(p);
		p *= q; // p = p * q
		System.out.println(p);
		p /= q; // p = p / q
		System.out.println(p);
		p %= q; // p = p % q
		System.out.println(p);
		p &= q; // p = p & q
		System.out.println(p);
		p |= q; // p = p | q
		System.out.println(p);
		p ^= q; // p = p ^ q
		System.out.println(p);
		p >>= q; // p = p >> q
		System.out.println(p);
		p <<= q; // p = p << q
		System.out.println(p);
		p >>>= q; // p = p >>> q
		System.out.println(p);
		
		
		//Ternary operator also called as Conditional Operator
		// return_type variable = (If) Expression ? (then) Statement1 : (else) Statement2
		int age = 18;
		String vote_Eligibility = (age >= 18) ? "Eligible" : "Not Eligible";
		System.out.println("Eligibile for voting ??  " + vote_Eligibility);
		
		int u = 10, v = 20;
		int res = (u > v) ? u : v;
		System.out.println("Greatest number among u and v is: " + res);
		
		
	}

}
