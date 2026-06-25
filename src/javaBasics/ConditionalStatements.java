package javaBasics;

public class ConditionalStatements {
	
	/*
	 * Conditional statements evaluate a condition and execute set of statements based on the result
	 * 
	 * Different Conditional Statements are
	 * if
	 * if else
	 * else if ladder
	 * nested if else
	 * Switch case
	 * 
	 * Switch case is used instead of complicated nested if else statements
	 */
	
	public static void main(String[] args) {
		
		int person_age = 19;
		
		// if statement		
		if (person_age >= 18)
			System.out.println("Person eligible for voting");
		
		
		// if else statement
		if (person_age >= 21)
			System.out.println("Person allowed into restaurents and bars");
		else
			System.out.println("Person not allowed into restaurents and bars");
		
		
		int num = -0;
		// else if statement
		if (num > 0) 
			System.out.println("Positive number");
		else if (num < 0)
			System.out.println("Negative number");
		else
			System.out.println("Zero");
		
		
		int x = 10, y = 30, z = 30;
		// else if ladder
		if (x > y && x > z)
			System.out.println("Largest number: " + x);
		else if (y > x && y > z)
			System.out.println("Largest number: " + y);
		else if (z > x && z > y)
			System.out.println("Largest number: " + z);
		else
			System.out.println("Please, provide valid set of numbers!!");
		
		
		//nested if else statement
		int age = 72;
		boolean isWeekend = false;
		if (age < 20) {
			if (isWeekend)
				System.out.println("Move Ticket Price: 300");
			else
				System.out.println("Movie Ticket Price: 250");
		} else if (age >= 20 && age < 35) {
			if (isWeekend)
				System.out.println("Movie Ticket Price: 220");
			else
				System.out.println("Movie Ticket Price: 180");
		} else if (age >= 35 && age <= 60) {
			if (isWeekend)
				System.out.println("Movie Ticket Price: 150");
			else
				System.out.println("Movie Ticket Price: 120");
		} else {
			if (isWeekend)
				System.out.println("Movie Ticket Price: 120");
			else
				System.out.println("Movie Ticket Prize: 100");
		}
		
		
		//switch statement
		int weekNum = 5;
		switch (weekNum) {
		case 1: System.out.println("Sunday"); break;
		case 2: System.out.println("Monday"); break;
		case 3: System.out.println("Tuesday"); break;
		case 4: System.out.println("Wednesday"); break;
		case 5: {
					System.out.println("This is srikanth");
					System.out.println("Thursday");
				} break;
		case 6: System.out.println("Friday"); break;
		case 7: System.out.println("Saturday"); break;
		default: System.out.println("Please provde a valid day number!!");
		}
		
		
	}

}
