package assignments;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

public class ArraysAssignments {
	
	public static void main(String args[]) {
		
		// Sum of elements
		int a[] = {1, 2, 3, 4, 5, 6, 10};
		int sum = 0;
		for (int i = 0; i < a.length; i++)
			sum += a[i];
		System.out.println(sum);
		
		
		// Printing even and odd number
		
		//count of even and odd number
		int even_Count = 0, odd_Count = 0;
		for (int x:a) {
			if (x % 2 == 0)
				even_Count++;
			else
				odd_Count++;	
		}
		System.out.println("Even: " + even_Count);
		System.out.println("Odd: " + odd_Count);
		
		// forming even and odd arrays for printing their elements
		int even[] = new int[even_Count];
		int odd[] = new int[odd_Count];
		
		int even_row = 0, odd_row = 0;
		for (int i = 0; i < a.length; i++) {
			if (a[i] % 2 == 0) {
				even[even_row] = a[i];
				even_row++;
			}
			else {
				odd[odd_row] = a[i];
				odd_row++;
			}
		}
		System.out.println(Arrays.toString(even));
		System.out.println(Arrays.toString(odd));
		
		
		// searching an element in array
		int ar[] = {1, 2, 3, 4, 3, 3};
		int search_element = 3;
		boolean isElementFound = false;
		for (int e:ar) {
			if (e == search_element) {
				isElementFound = true;
				break;
			}
		}
		if (isElementFound)
			System.out.println("Element Found");
		else
			System.out.println("Element not found");
		
		
		// number of occurrences of an element in array
		int num_occurence = 0;
		for (int e:ar) {
			if (e == search_element)
				num_occurence++;
		}
		System.out.println("Number of occurrences: " + num_occurence);
			
		
		// sorting elements in ascending order
		int arr_asc[] = {20, 40, 15, 9, 93, 67};
		for (int i = 0; i < arr_asc.length; i++) {
			for (int j = i+1; j < arr_asc.length; j++) {
				int temp; // --> used for swapping the numbers
				if (arr_asc[i] > arr_asc[j]) {
					temp = arr_asc[i];
					arr_asc[i] = arr_asc[j];
					arr_asc[j] = temp;
				}
			}
		}
		

		for(int x:arr_asc)
			System.out.print(x + " ");
		
		System.out.print("\n");
		
			
		// sorting of elements in descending order
		int array[] = {86, 73, 90, 21, 119, 42, 9, 10};
		for (int i = 0; i < array.length; i++) {
			for (int j = i; j < array.length; j++) {
				int temp; // --> used for swapping the numbers and their positions
				if (array[i] < array[j]) {
					temp = array[i];
					array[i] = array[j];
					array[j] = temp;
				}
			}
		}
		System.out.println(Arrays.toString(array));
		
		
		// Largest and Smallest elements in array
		int arra[] = {3, 8, 2, 9, 7, 1, 19, 23, 4};
		int largest = arra[0], smallest = arra[0];
		for (int i:arra) {
			if (i > largest)
				largest = i;
			else if (i < smallest)
				smallest = i;
		}
		System.out.println(Arrays.toString(arra));
		System.out.println("Largest Element is: " + largest);
		System.out.println("Smallest Element is: " + smallest);
		Arrays.sort(arra);
		System.out.println(Arrays.toString(arra));
		
		
		// finding smallest element in 3*3 matrix
		int arrPrac[][] = { {12, 32, 66},
					   		{77, 100, 58},
					   		{93, 07, 48}
						};
		
		int rowMin = arrPrac[0][0], colMax = arrPrac[0][0];
		for(int i=0; i<arrPrac.length; i++) {
			for(int j=0; j<arrPrac[i].length; j++) {
				if(arrPrac[i][j]<=rowMin) {
					rowMin = arrPrac[i][j];
					for(int k=0; k<arrPrac.length; k++) {
						if(arrPrac[k][j]>=colMax)
							colMax=arrPrac[k][j];
					}
				}
			}
		}
		System.out.println(rowMin);
		System.out.println(colMax);
		
		
		// find number of occurrences of each number in an array
		int arrayNum[] = {3, 5, 6, 2, 1, 2, 5, 5, 9, 6, 1, 3, 4, 0, 9, 3, 2, 5, 6, 7, 8, 1};
		
		ArrayList<Integer> arrList = new ArrayList<Integer>();
		for(int i=0; i<arrayNum.length; i++) {
			int repeat = 0;
			if(!arrList.contains(arrayNum[i])) {
				arrList.add(arrayNum[i]);
				repeat++;
				for(int j=i+1; j<arrayNum.length; j++) {
					if(arrayNum[i]==arrayNum[j])
						repeat++;
				}
				System.out.println(arrayNum[i]+" - "+repeat);
			}
		}
		
		HashMap<Integer, Integer> hashMap = new HashMap<Integer, Integer>();
		for(int i=0; i<arrayNum.length; i++) {
			int repeat = 0;
			if(!hashMap.containsKey(arrayNum[i])) {
				repeat++;
				for(int j=i+1; j<arrayNum.length; j++) {
					if(arrayNum[i]==arrayNum[j])
						repeat++;
				}
				hashMap.put(arrayNum[i],repeat);
			}
		}
		
		Iterator<Entry<Integer, Integer>> it= hashMap.entrySet().iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
			//Entry<Integer, Integer> entry = it.next();
			//System.out.println(entry.getKey()+" - "+entry.getValue());
		}
			
		
	}

}
