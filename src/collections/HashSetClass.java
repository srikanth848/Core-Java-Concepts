package collections;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/*
 * HashSet is a class which is implementing Set interface
 * 
 * - Can store heterogeneous data (different types of data)
 * - insertion order is not preserved
 * - cannot have duplicate elements/data
 * - can have only one null
 * - dynamic Array in nature (not restricted to specific range)
 * - insertion, modify, remove, access specific element is not possible in HashSet through index
 * - can remove specific element through value
 * - get() and set() methods are not possible here as HashSet doesn't store the values in order (index)
 */

public class HashSetClass {

	
	public static void main(String args[]) {
		
		// declaration
		HashSet hashSet = new HashSet();
		Set set = new HashSet();
		
		HashSet<Integer> intHasSet = new HashSet<Integer>();
		
		hashSet.add(100);
		hashSet.add("Srikanth");
		hashSet.add(true);
		hashSet.add(34.23443);
		hashSet.add(null);
		hashSet.add(100);
		hashSet.add(null);
		hashSet.add('R');
		
		System.out.println(hashSet);
		
		System.out.println(hashSet.size());
		
		hashSet.remove(null);
		System.out.println(hashSet);
		
		System.out.println(hashSet.isEmpty());
		
		System.out.println(hashSet.contains('R'));
		
		// reading elements
		
		// usual for loop can't be used as data is not stored in ordered manner
		
		// for each loop
		for (Object x:hashSet)
			System.out.println(x);
		
		// Iterator
		Iterator<Object> it = hashSet.iterator();
		while(it.hasNext())
			System.out.println(it.next());			
		
		// converting HashSet into ArrayList
		ArrayList list = new ArrayList(hashSet);
		System.out.println(list);
		System.out.println(list.get(2));
		
		hashSet.clear();
		System.out.println(hashSet.isEmpty());
		
		
	}
	
}
