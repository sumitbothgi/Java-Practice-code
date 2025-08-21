package Collection;

import java.util.LinkedList;

public class LList
{
	public static void main(String[] args) 
	{
		//doubly linkedList stored the data
		LinkedList name = new LinkedList();
		
		name.add("Sumit");
		name.add("Narayan");
		name.add("Mahesh");
		System.out.println("LinkedList :"+name);
		
		//add First element
		name.addFirst("Boss");
		System.out.println("LinkedList : "+name);
		
		//middle add element
		name.add(4,"sonpari");
		System.out.println("LinkedList : "+name);
		
		//last element stored 
		name.add("onkar");
		
		//other way to add last element 
		name.addLast("shubham");
		System.out.println("LinkedList : "+name);
		
		//middle add element
		name.add(0,"GOD");
		System.out.println("LinkedList : "+name);
		
		//remove index wise
		name.remove(0);
		System.out.println("LinkedList : "+name);
		
		//remove method is use to delete the first element
		name.remove();
		System.out.println("LinkedList : "+name);
		
		//other way to delete the fist element
		name.removeFirst();
		System.out.println("LinkedList : "+name);
		System.out.println("----------------------");
		
		//display the elements one by one 
		for(Object obj :name)
		{
			System.out.println(obj);
		}

	}

}
