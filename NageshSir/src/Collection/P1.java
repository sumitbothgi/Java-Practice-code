/* 
 * Write a java program to add 12 heterogenous object int ArrayList
 * 1) Read Dynamic input from the user
 * 2) print the all the object in FIFO
 * 3)  	a)Access all the object one-by-one by using get()  in foeward 
 * 		direction
 * 	   	b) By using for each loop in forward direction 
 * 		c) Using Iterator Interace use and print forward direction 
 * 		d) Using ListIterator() in forward and backword direction 
 * */


package Collection;

import java.util.Scanner;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.ArrayList;

public class P1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayList arr = new ArrayList();
		System.err.println("----Enter the 12 Different Name -----");
		for(int i=0;i<12;i++)
		{
			System.out.print("Enter the name : " +i+ " : ");
			String name = sc.nextLine();
			arr.add(name);
			
		}
		System.out.println("-----------------------------------");
		
		//First In First Out 
		System.err.println("In Object in FIFO Order :");
		for(Object Obj:arr)
		{
			System.out.println("FIFO Order : "+Obj);
			
		}
		System.out.println("-----------------------------------");
		
		
		//access all the object using get(index) in backword Direction
		for(int i=arr.size()-1;i>=0;i--)
		{
			System.out.println("Backword Direction :" +arr.get(i));
		}
		System.out.println("-----------------------------------");
		
		
		//access in all the object in forward direction
		System.err.println("In Object in Forward Direction :");
		
		 for(Object Obj1 : arr)
		 {
			 System.out.println("Object in Forward direction : "+Obj1);
		 }
		  System.out.println("-----------------------------------------------");
		  
		  
		 //access all the object by using Iterator method in forward 
		 // direction 
		 System.err.println("Object in Forward Direction by using Iterator ");
		 
		 Iterator itr = arr.iterator();
		 while(itr.hasNext())
		 {
			 System.out.println("Object in forward direction by using Iterator : "+itr.next());
			 
		 }
		 System.out.println("----------------------------------------------------");
		 
		 
		 //access all object using ListIterator in FD
		 System.err.println("Object in forward direction by using ListIterato ");
		 ListIterator ListItr = arr.listIterator();
		 while(ListItr.hasNext())
		 {
			 System.out.println("ListItertor in forward direction : " +ListItr.next());
		 }
		 System.out.println("----------------------------------------------------");
		 
		 
		//access all object using ListIterator in BackWord Direction 
		 System.err.println("ListIterator in BackWord Direction ");
		 while(ListItr.hasPrevious())
		 {
			 System.out.println("BackWord Direction : "+ListItr.previous());
		 }
		 System.out.println("---------------------------------------------------------------");
		 
		 
		 //remove the list fist and last object
		if(!arr.isEmpty())
		{
			arr.remove(arr.size()-1);
		}
		
		
		System.err.println("Removing the object in Fist and Last  ");
		for(Object O:arr)
		{
			System.out.println("Removing the object in Fist and Last : "+O);
		}
		System.out.println("-------------------------------------------------------");
		
		
		//check if the list contains null object
		if(arr.contains(null))
		{
			System.out.println("Yes,null object exist....");
		}
		else
		{
			System.out.println("Null object does not existed...");
		}
		
		System.out.println("Thank you !!!");
	}

}
