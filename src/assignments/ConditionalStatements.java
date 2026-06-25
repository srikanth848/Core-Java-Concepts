package assignments;

public class ConditionalStatements {
	
	public static void main(String[] args) {
		
		//** Largest of 2 number
		
		int a = 19, b = 10;
		
		// Using if else statements
		if (a > b)
			System.out.println("Largest number is: " + a);
		else
			System.out.println("Largest number is: " + b);
		
		// Using ternary operator
		System.out.println("Largest number is: " + ((a > b) ? a : b));
		
		
		//** Smallest of 3 numbers
		
		int x = 3, y = 2, z = 1;
		if (x < y && x < z)
			System.out.println("Smallest number is: " + x);
		else if (y < x && y < z)
			System.out.println("Smallest number is: " + y);
		else if (z < x && z < y)
			System.out.println("Smallest number is: " + z);
		
		
		//** Even or Odd
		// using if else statements
		int num = 100;
		if (num % 2 == 0)
			System.out.println("Even");
		else
			System.out.println("Odd");
		
		// using ternary operator
		System.out.println((num % 2 == 0 ? "Even" : "Odd"));
		
		
		//** Leap Year
		int year = 2024;
		if (year % 4 == 0) {
			if (year % 100 == 0 && year % 400 != 0)
				System.out.println(year + " is not a Leap year.");
			else 
				System.out.println(year + " is a Leap year.");
		} else
			System.out.println(year + " is not a Leap year.");
		
		
		//** Day number based on day name
		String weekName = "Sunday";
		
		switch (weekName) {
		case "Sunday": System.out.println(1); break;
		case "Monday": System.out.println(2); break;
		case "Tuesday": System.out.println(3); break;
		case "Wednesday": System.out.println(4); break;
		case "Thursday": System.out.println(5); break;
		case "Friday": System.out.println(6); break;
		case "Saturday": System.out.println(7); break;
		default: System.out.println("Please enter a valid day name!!");
		}
		
		
		// Multiple statements under switch cases
		switch ("Numbers") {
		case "Numbers": {
			System.out.println(1);
			System.out.println(2);
			System.out.println(3);
			break;
		}
		case "Alphabets": {
			System.out.println("A");
			System.out.println("B");
			System.out.println("C");
			break;
		}
		}
		
		
		//Month number based on Month name
		String month = "November";
		
		switch (month) {
		case "January": System.out.println(1); break;
		case "February": System.out.println(2);	break;
		case "March": System.out.println(3); break;
		case "April": System.out.println(4); break;
		case "May": System.out.println(5); break;
		case "June": System.out.println(6);	break;
		case "July": System.out.println(7);	break;	
		case "August": System.out.println(8); break;
		case "September": System.out.println(9); break;
		case "October": System.out.println(10);	break;
		case "November": System.out.println(11); break;
		case "December": System.out.println(12); break;
		default: System.out.println("Enter a valid month");
		}		
		
		
	}

}
