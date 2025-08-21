package Collection;

import java.util.ArrayDeque;

public class A_Deque 
{
	public static void main(String[] args) 
	{
		ArrayDeque name = new ArrayDeque();
		name.add("Ankit");
		name.add("Deepak");
		name.add("Vunsuk wangdu");
		System.out.println("Array Deque Elements : "+name);
		
		//remove elements first
		name.remove();
		System.out.println("Array Deque remove Elements : "+name);
		

	}

}
