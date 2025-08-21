package Collection;

import java.util.Stack;

public class Stack1 {

	public static void main(String[] args) 
	{
		//why is stack is used?
	// add  element in last and last element in remove fist.
		Stack name = new Stack();  //or LIFO operation do by using stack
		name.push("Amar");
		name.push("Sumit");
		name.push("Akash");
		System.out.println("Stack Object :"+name);
		
//		for(Object obj: name)
//		{
//			System.out.println("Stack Object : "+obj);
//		}

		//remove element
		name.pop();
		System.out.println(name);
	}

}
