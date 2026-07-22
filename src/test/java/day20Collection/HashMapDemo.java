package day20Collection;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

public class HashMapDemo {

	public static void main(String[] args) {
		// declarartion
		//HashMap hm=new HashMap();
		//Map hm=new HashMap();
		
		HashMap<Integer,String> hm=new HashMap<Integer,String>();
		
		//Adding pairs
		hm.put(101, "John");
		hm.put(102, "Shree");
		hm.put(101, "Joh");//the old value will be replaced
		hm.put(103, "Acchu");
		hm.put(104, "Hith");
		
		System.out.println(hm);//{101=Joh, 102=Shree}-->This represents list(curly brace repreent list)
		
		System.out.println("Size of HashMap :"+hm.size());
		
		//remove pair
		hm.remove(102);//102 is key
		System.out.println("After removing :"+hm);
		
		//access value of the key
		hm.get(104);
		System.out.println(hm);
		
		
		//get all the keys from hashmap
		System.out.println(hm.keySet());//[101, 103, 104]
		
		//get only values
		System.out.println(hm.values());//[Joh, Acchu, Hith]--->Printing it as set(square brace represent set)
		
		//to get both key and values
		System.out.println(hm.entrySet());
				
		//Reading data from hashMap
		//Using for each loop
	/*
	 	for(int k:hm.keySet())
	 
		{
			System.out.println(k+" "+hm.get(k));
		}
*/
		//Using Iterator
		Iterator<Entry<Integer,String>> it=hm.entrySet().iterator();
		while(it.hasNext())
		{
			Entry<Integer,String>entry=it.next();
			System.out.println(entry.getKey()+" "+entry.getValue());
		}
		
		//to clear
		hm.clear();
		System.out.println("map is empty or not:"+hm.isEmpty());
	}

}
