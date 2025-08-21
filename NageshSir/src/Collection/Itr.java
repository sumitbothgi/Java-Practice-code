
package Collection;

import java.util.ArrayList;

import java.util.Iterator;

/**Iterator interface implemented by iterator class
 * interator interface has two methods
 * 1) next method : next method is return next object in forward direction
 * 2) hasNext method : hasNext method is used to check wheather the 
 * collection has next objet or not
 * if next object is present then it will return true
 * if next object is not present it will return false 
 * 
 */
public class Itr 
{
	public static void main(String[] args) 
	{
	ArrayList a = new ArrayList();
	a.add("Ganesh");
	a.add("Khrishna");
	a.add("Radhe");
	System.out.println(a);
	
	Iterator i = a.iterator();
	while(i.hasNext())
	{
		System.out.println(i.next());
	}

	}

}
