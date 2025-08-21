package Collection;

import java.util.ArrayList;
import java.util.Iterator;

public class C05 
{
	public static void main(String[] args) 
	{
		ArrayList a=new ArrayList();
		a.add(10);
		a.add('S');
		a.add("Sheela");
		a.add(100.10);
		a.add(true);
		
//		implemented by iterator class 
		Iterator i =a.iterator();
		
		while (i.hasNext())
		{
			System.out.println(i.next());
		}
		
	}
}
