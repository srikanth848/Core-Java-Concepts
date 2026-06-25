package collections;

import java.util.List;

import classObjects.Employee;

import java.util.ArrayList;
import java.util.Iterator;


/*
 * ArrayList is a class which is implementing List interface
 * 
 * - Can store heterogeneous data (different types of data)
 * - insertion order is preserved (index)
 * - can have duplicate elements/data
 * - can have multiple nulls
 * - dynamic Array in nature (not restricted to specific range)
 * - modify, remove, access specific element are possible in ArrayList through index
 * 
 * Iterator is used only with collections for reading the elements
 * 
 */

public class ArrayListClass {
	
	public static void main(String args[]) {
		
		// declaration
		
		// for storing heterogeneous data
		// created class object referred by the class
		ArrayList arList = new ArrayList();
		
		// created class object referred by List Interface		
		List list = new ArrayList();
		
		// for storing homogeneous data
		ArrayList<Integer> intArrayList = new ArrayList<Integer>();
		List stringList = new ArrayList<String>();
		List<Employee> listInt = new ArrayList();
		
		// adding elements into ArrayList
		list.add("Srikanth");
		list.add(100);
		list.add(23.5);
		list.add(true);
		list.add("Java");
		list.add(null);
		list.add(null);
		list.add(100);
		list.add('A');
		
		// Printing ArrayList
		System.out.println(list);
		
		// Inserting element at 4th Position
		list.add(4, "Python");
		System.out.println(list);
		
		// Retrieving element from specific position (Index)
		System.out.println(list.get(0));
		
		// removing an element
		list.remove(1);
		System.out.println(list);
		
		// checking whether ArrayList contains specific element
		System.out.println(list.contains("Python"));
		
		// Size of the ArrayList
		System.out.println(list.size());
		
		// modifying the element
		list.set(6, 143);
		System.out.println(list);
		
		// reading elements
		
		// usual for loop
		for (int i=0; i<list.size(); i++)
			System.out.println(list.get(i));
		
		// for each loop
		for (Object x:list)
			System.out.println(x);
		
		// Iterator
		// we are not creating any object here, just created reference variable of Iterator type for storing the element
		// Iterator <Object> ---> here type is optional
		Iterator it = list.iterator();
		while(it.hasNext())
			System.out.println(it.next());
		
		// Checking whether ArrayList is empty
		System.out.println(list.isEmpty());
		
		// removing all the elements or clearing ArrayList
		list.clear();
		System.out.println(list.isEmpty());
		
	}

}
