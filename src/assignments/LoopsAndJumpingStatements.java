package assignments;

public class LoopsAndJumpingStatements {
	
	public static void main(String[] args) {
		
		// multiples of 3 are skipped
		System.out.print("Multiples of 3 are: ");
		for (int p = 1; p <= 20; p++) {
			if (p % 3 == 0)
				continue;
			System.out.print(p + " ");
		}
		
		System.out.print("\n");
		
		
		// adding digits in a number
		int a = 12345, added_num = 0;
		while (a > 0) {
			int temp = a % 10;
			added_num += temp;
			a /= 10;
		}
		System.out.println("Addition of digits in the given number: " + added_num);
		
		
		// reversing a number
		int b = 12345, rev_num = 0;
		while (b > 0) {
			int temp = b % 10;
			rev_num = rev_num*10 + temp;
			b /= 10;
		}
		System.out.println("Reversed number is: " + rev_num);
		
		
		// given number is palindrome or not
		int c = 123454321, pal_num = 0, temp_num;
		temp_num = c;
		while (temp_num > 0) {
			int temp = temp_num % 10;
			pal_num = pal_num*10 + temp;
			temp_num /= 10;
		}
		System.out.println(((pal_num == c) ? "Palindrome number" : "Not a Palindrome number"));	
		
		
		// number of digits in a number
		long d = 8736237862387238734L, num_dig = 0;
		while (d > 0) {
			num_dig++;
			d /= 10;
		}
		System.out.println("number of digits in the given number: " + num_dig);
		
		// another way to find number of digits in a number
		System.out.println(Long.toString(8736237862387238734L).length());
		
		
		//count number of even and odd digits in a number
		long e = 8736237000117238734L, even_dig = 0, odd_dig = 0;
		while (e > 0) {
			if (e % 2 == 0)
				even_dig++;
			else
				odd_dig++;
			e /= 10;
		}
		System.out.println("Even digits: " + even_dig);
		System.out.println("Odd digits: " + odd_dig);
		
		
		// printing a table
		int t = 6;
		for (int i = 1; i <= 20; i++)
			System.out.println(t + " * " + i + " = " + t*i);
		
		
		// print first 100 prime number
		System.out.print("First 100 prime numbers are: ");
		for (int i = 1; i <= 100; i++) {
			int count = 0;
			for (int j = 1; j <= i; j++) {
					if (i % j == 0)
						count++;
			}
			if (count <= 2 && i > 1)
				System.out.print(i + " ");
		}
		
		
		// factorial of a given number
		int fact_num = 6, factorial = 1;
		for (int i = 1; i <= fact_num; i++)
			factorial  *= i;
		System.out.print("\nFactorial of the given number is: " + factorial);
		
		
		// fibonacci series
		int n1 = 0, n2 = 1, sum = 0;
		System.out.print("\nFibonacci Series: "+ n1 + " "+ n2);
		for (int i = 2; i < 10; i++) {
			sum = n1 + n2;
			n1 = n2;
			n2 = sum;
			System.out.print(" "+ sum);
		}
		
		System.out.println();
		
		// generating a random alphanumeric string
		int length = 10;
		StringBuilder sb = new StringBuilder();
		String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
		for (int i = 0; i < length; i++) {
			int index = (int)(characters.length() * Math.random());
			sb.append(characters.charAt(index));
		}
		System.out.println(sb);
				
	}
}
