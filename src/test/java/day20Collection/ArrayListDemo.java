package day20Collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArrayListDemo {

	public static void main(String[] args) {

		// Declaration(heterogeneous data) no specific size needed
		ArrayList mylist = new ArrayList();

		// Child class object can be hold in parent class variable
		// List mylist=new ArrayList();

		// Arraylist to store same(homogeneous data) type of data
		// ArrayList <Integer>mylist=new ArrayList<Integer>();
		// ArrayList <Employee>mylist=new ArrayList<Employee>();

		// Adding data into ArrayList
		mylist.add(100);
		mylist.add(10.5);
		mylist.add("a");
		mylist.add(null);
		mylist.add(true);
		mylist.add(null);
		mylist.add(10.5);

		// size of arraylist
		System.out.println("Size of an arraylist: " + mylist.size());

		// printing arraylist
		System.out.println("Printing data from arraylist: " + mylist); // [100, 10.5, a, null, true, null, 10.5]

		// Remove element from arraylist
		mylist.remove(5);//5 is the index of element 
		System.out.println("After removing :" + mylist);// [100, 10.5, a, null, true, 10.5]
		
		//adding element in the middle of arraylist if we just add by using add method ,element will get added  in the end
		//Below method is overloaded method
		mylist.add(2,'a');
		System.out.println("After Insertion of element :"+mylist);//[100, 10.5, a, a, null, true, 10.5]
		
		//change/modify element in the arraylist
		mylist.set(2,"python");
		System.out.println("After modification of element :"+mylist);//[100, 10.5, python, a, null, true, 10.5]

		
	//access specific element from an array list
		System.out.println(mylist.get(3));//here 3 is the index
		
		//Reading all the elements from arrayList
		
		//Approach 1:using normal for loop
		
		/*
		 for(int i=0;i<mylist.size();i++)
		{
			System.out.println(mylist.get(i));
		}
		*/
		
		//Approach 2:Using enhanced for loop
		for(Object x:mylist)
		{
			System.out.println(x);
		}
		
		//using iterator
		Iterator it=mylist.iterator();
		//Iterator <Object> it=mylist.iterator(); //to specify the angular barckets it is opional
		//System.out.println(it.next());//if we don't use while loop it will return first element in arraylist
		
		/*
		while(it.hasNext())
		{
			System.out.println(it.next());
		}
		*/
		//Checking arraylist is empty or not
		System.out.println("Is arraylist empty :"+mylist.isEmpty());
		
		//remove all the elements from arraylist
		ArrayList myList2= new ArrayList();
		myList2.add(100);
		myList2.add(10.5);
		myList2.add(true);
		myList2.add("a");
		mylist.removeAll(myList2);
		System.out.println("After removing :"+mylist);
		
		//remove all the elements/clear
		mylist.clear();
		System.out.println("After removing :"+mylist);
	}

}
