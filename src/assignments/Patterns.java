package assignments;

import java.util.Scanner;

public class Patterns {
	
	public static void main(String aregs[]) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("please provide the number: ");
		int n = sc.nextInt();
		sc.close();
		System.out.print("\n");
		
		/*
		 *1
		 *12
		 *123
		 *1234
		 *12345
		 */
		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= i; j++)
				System.out.print(j);
			System.out.print("\n");
		}
		System.out.print("\n");
		
		
		/*
		 *1
		 *22
		 *333
		 *4444
		 *55555
		 */
		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= i; j++)
				System.out.print(i);
			System.out.print("\n");
		}
		System.out.print("\n");
		
		
		/*
		 *    1
		 *   22
		 *  333
		 * 4444
		 *55555
		 */

		for (int i = 1; i <= n; i++) {
			for (int j = n; j > i; j--)
				System.out.print(" ");
			for (int j = 1; j <= i; j++)
				System.out.print(i);
			System.out.print("\n");
		}
		System.out.print("\n");
		
		
		/*
		 *    1
		 *   12
		 *  123
		 * 1234
		 *12345
		 */

		for (int i = 1; i <= n; i++) {
			for (int j = n; j > i; j--)
				System.out.print(" ");
			for (int j = 1; j <= i; j++)
				System.out.print(j);
			System.out.print("\n");
		}
		System.out.print("\n");
		
		
		/*
		 * 55555
		 * 4444
		 * 333
		 * 22
		 * 1
		 */
		for (int i = n; i >= 1; i--) {
			for (int j = 1; j <= i; j++)
				System.out.print(i);
			System.out.print("\n");
		}
		System.out.print("\n");
		
		
		/*
		 * 12345
		 * 1234
		 * 123
		 * 12
		 * 1
		 */
		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= n-(i-1); j++)
				System.out.print(j);
			System.out.print("\n");
		}
		System.out.print("\n");
		
		
		/*
		 * 55555
		 *  4444
		 *   333
		 *    22
		 *     1
		 */
		for (int i = n; i >= 1; i--) {
			for (int j = n; j > i; j--)
				System.out.print(" ");
			for (int j = 1; j < i+1; j++)
					System.out.print(i);
			System.out.print("\n");
		}
		System.out.print("\n");
		
		
		/*
		 * 54321
		 *  4321
		 *   321
		 *    21
		 *     1
		 */
		for (int i = 1; i <= n; i++) {
			for (int j = (i-1); j >=1; j--)
				System.out.print(" ");
			for ( int j = n-(i-1); j >= 1; j--)
				System.out.print(j);
			System.out.print("\n");
		}
		System.out.print("\n");
		
		
		/*
		 *     1
		 *    121
		 *   12321
		 *  1234321
		 * 123454321
		 */
		for (int i = 1; i <= n; i++) {
			for (int j = n; j > i; j--)
				System.out.print(" ");
			for (int j = 1; j <= i; j++)
				System.out.print(j);
			for (int j = i; j > 1; j--)
				System.out.print(j-1);
			System.out.print("\n");
		}
		System.out.print("\n");
		
		
		/*
		 *     1
		 *    212
		 *   32123
		 *  4321234
		 * 543212345
		 */
		for (int i = 1; i <= n; i++) {
			for (int j = n; j > i; j--)
				System.out.print(" ");
			for (int j = i; j >= 1; j--)
				System.out.print(j);
			for (int j = 1; j < i; j++)
				System.out.print(j+1);
			System.out.print("\n");
		}
		System.out.print("\n");
		
		
		/*
		 *     1
		 *    121
		 *   12321
		 *  1234321
		 * 123454321
		 *  1234321
		 *   12321
		 *    121
		 *     1
		 */
		for (int i = 1; i <= n; i++) {
			for (int j = n; j > i; j--)
				System.out.print(" ");
			for (int j = 1; j <= i; j++)
				System.out.print(j);
			for (int j = i; j > 1; j--)
				System.out.print(j-1);
			System.out.print("\n");
		}
		for (int i = 1; i <= n-1; i++) {
			for (int j = 1; j <= i; j++)
				System.out.print(" ");
			for (int j = 1; j <= n - i; j++)
				System.out.print(j);
			for (int j = n - i; j > 1; j--)
				System.out.print(j-1);
			System.out.print("\n");
		}
		System.out.print("\n");
		
		

		/*
		 *     1
		 *    212
		 *   32123
		 *  4321234
		 * 543212345
		 *  4321234 
		 *   32123 
		 *    212 
		 *     1
		 */
		for (int i = 1; i <= n; i++) {
			for (int j = i; j < n; j++)
				System.out.print(" ");
			for (int j = i; j >= 1; j--)
				System.out.print(j);
			for (int j = 1; j < i; j++)
				System.out.print(j+1);
			System.out.print("\n");
		}
		for (int i = 1; i <= n-1; i++) {
			for (int j = 1; j <= i; j++)
				System.out.print(" ");
			for (int j = n-i; j >= 1; j--)
				System.out.print(j);
			for (int j = 1; j < n-i; j++)
				System.out.print(j+1);
			System.out.print("\n");
			
		}
		System.out.print("\n");
		
		
		/*
		 * 1 2 3 4
		 * 5 6 7
		 * 8 9
		 * 10
		 */
		
		int seqNum=1;
		for (int i=0; i<n; i++) {
			for (int k=i; k<n; k++) {
				System.out.print(seqNum+" ");
				seqNum++;
			}
			System.out.print("\n");
		}
		System.out.print("\n");
		
		
		/*
		 * 1
		 * 2 3
		 * 4 5 6
		 * 7 8 9 10
		 */
		
		int seqNumInv = 1;
		for (int i=0; i<n; i++) {
			for (int j=0; j<=i; j++) {
				System.out.print(seqNumInv+" ");
				seqNumInv++;
			}
			System.out.print("\n");
		}
		
		
		
	}

}
