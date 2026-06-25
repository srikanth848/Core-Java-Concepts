package collections;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

/*
 * HashMap is a class which is implementing Map Interface
 * 
 * - Data stored in key, value pairs
 * - key should be unique and values can be duplicate
 * - accessing, removal, insertion, modification operations are possible using keys
 * - dynamic in nature
 */

public class HashMapClass {
	
	public static void main(String args[]) {
		
		// declaration
		HashMap hm = new HashMap();
		Map m = new HashMap();
		
		HashMap<Integer, String> hmap = new HashMap<Integer, String>();
		
		// heterogeneous
		hm.put(101, "Srikanth");
		hm.put("Srikanth", "Akanksha");
		hm.put("Akanksha", "Riyansh");
		hm.put('A', "Tiggy");
		
		System.out.println(hm);
		
		// insertion
		hm.put(100, "Family");
		System.out.println(hm);
		
		// modifying value of key
		hm.replace('A', "Riyansh");
		System.out.println(hm);
		
		// entry removal using key
		hm.remove(101);
		System.out.println(hm);
		
		// retrieving the value of a key
		System.out.println(hm.get("Srikanth"));
		
		// size of HashMap
		System.out.println(hm.size());
		
		// retrieving only keys		
		System.out.println(hm.keySet());
		
		// retrieving only values		
		System.out.println(hm.values());
		
		// retrieving entries
		System.out.println(hm.entrySet());
		
		// for each loop
		for(Object x:hm.entrySet())
			System.out.println(x);
		
		// Iterator
		Iterator it = hm.entrySet().iterator();
		while(it.hasNext())
			System.out.println(it.next());
		
		// retrieving values using keys
		Iterator ilt = hm.keySet().iterator();
		while(ilt.hasNext())
			System.out.println(hm.get(ilt.next()));
		
		hmap.put(101, "Srikanth");
		hmap.put(102, "Akanksha");
		hmap.put(103,  "Tiggy");
		
		for(int key:hmap.keySet())
			System.out.println(key+" "+hmap.get(key));
		
		Iterator<Entry<Integer, String>> It = hmap.entrySet().iterator();
		
		while(It.hasNext()) {
			Entry<Integer, String> entry = It.next();
			System.out.println(entry.getKey()+" "+entry.getValue());
		}
		
		hm.clear();
		System.out.println(hm.isEmpty());
		
		System.out.println(hmap.containsKey(101));
		System.out.println(hmap.containsValue("Riyansh"));
		
	}

}
