package javaBasics;

public class ArraysConcepts {
	
	/*
	 * Array is derived data type
	 * 
	 * Array is a collection of elements of same data type (homogeneous)
	 * 
	 * Types of arrays
	 * Single Dimensional
	 * Two Dimensional/Multi Dimensional
	 * 
	 * Enhanced for loop (for each loop) is applicable only for Arrays/Collections/Objects
	 * 
	 * Objects can store heterogeneous data
	 */
	
	public static void main(String[] args) {
		
		//** Single Dimensional Array
		
		// Array declaration and initialization
		int a[];
		int[] ar = {100, 200, 300, 400, 500};
		int []arr = new int[5];
		int [] array = new int[5];
		
		arr[0] = 1;
		arr[1] = 2;
		arr[2] = 3;
		arr[3] = 4;
		arr[4] = 5;
		
		// Length of an array
		System.out.println(array.length);
		a = new int[2];
		System.out.println(a.length);
		
		// Reading a single element from an array		
		System.out.println(ar[3]);
		
		// Reading multiple elements from an array --> for loop
		for (int i = 0; i<arr.length; i++) {
			System.out.println(arr[i]);
		}
		
		// Reading multiple elements from an array --> for each loop
		for (int x:ar) {
			System.out.print(x + " ");
		}
		System.out.print("\n");
		
		
		//** Two Dimensional Array
		
		// Array declaration and initialization
		int ar1[][];
		int []ar2[] = { {1,2},
				        {3,4}
					  };
		int[][] ar3 = new int[2][2];
		int [][] ar4 = new int[3][2];
		
		ar3[0][0] = 100;
		ar3[0][1] = 201;
		ar3[1][0] = 300;
		ar3[1][1] = 438;
		
		// number of rows and columns
		System.out.println("Number of rows: "+ar4.length);
		System.out.println("Number of columns: "+ar4[0].length);
		
		ar1 = new int[4][4];
		ar2 = new int[3][2];
		System.out.println(ar1.length);
		System.out.println(ar2[0].length);
		
		// Reading a single element from an array		
		System.out.println(ar3[1][0]);
		
		// Reading multiple elements from an array --> for loop
		for (int r = 0; r<ar3.length; r++) {
			for (int c = 0; c<ar3[r].length; c++)
				System.out.print(ar3[r][c]+" ");
			System.out.println();
		}
		
		// Reading multiple elements from an array --> for each loop
		for (int x[]:ar3) {
			for (int y:x)
				System.out.print(y+" ");
			System.out.println();
		}
		
		
		//Storing all types of data in a single array ---> Object
		Object x[][] = { {10, 25.6, 'A'}, {"Srikanth", true}};
		for (Object i[]:x) {
			for (Object j:i)
				System.out.println(j);
		}
		
		String names[] = new String[6];
		names[0] = "Srikanth";
		names[1] = "Akanksha";
		names[2] = "Tiggy";
		names[3] = "Sridhar";
		names[4] = "Kistaiah";
		names[5] = "Padma";
		for (String name:names) {
			System.out.println(name);
		}
		
		
	}

}
