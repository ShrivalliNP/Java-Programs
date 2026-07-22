package day20Collection;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class HashSetDemo {

	public static void main(String[] args) {
		//Declaration
		HashSet myset=new HashSet();//Heterogeneous data is allowed
		//Set myset=new HashSet();
		
		//if we want to store only homogeneous data
		//HashSet <String>myset=new HashSet<String>();
		
		//adding elements to hashset
		myset.add(100);
		myset.add(10.5);
		myset.add(true);
		myset.add(null);
		myset.add('A');
		myset.add("true");
		
		//printing hashset
		System.out.println(myset);//[null, A, 100, 10.5, true, true]
		
		//Removing elements
		myset.remove(10.5);
		System.out.println(myset);//[null, A, 100, true, true]
		
		//Inserting element //Not possible
		
		//access specific value //not possible directly but we can do workaround
		
		//Converting HashSet to ArrayList
		ArrayList al=new ArrayList(myset);
		System.out.println(al);//[null, A, 100, true, true]
		System.out.println(al.get(2));//100

		//Read all the elements using for each loop but not possible using normal for loop since it doesn't follow indexing
		/*for(Object x:myset)
		{
			System.out.println(x);
		}

	}*/
	
	//Using iterator
	
	Iterator <Object> it=myset.iterator();
	while(it.hasNext())
	{
		System.out.println(it.next());
	}

	//clearing all elements
	myset.clear();
	System.out.println(myset.isEmpty());//true
	
	//size of hashset
	System.out.println("Size of hashset :"+myset.size());
}
}
