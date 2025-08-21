
package Collection;
import java.util.ArrayList;
import java.util.ListIterator;

class LItr
{
	public static void main(String[] args) 
	{
		ArrayList a = new ArrayList();
		a.add("Anu");
		a.add("ramu");
		a.add("sharanu");
		System.out.println(a);
		System.out.println("====forwar Direction===");
		ListIterator i=a.listIterator();
		while(i.hasNext())
		{
			System.out.println(i.next());
		}
		System.out.println("===Backword direction===");
		while(i.hasPrevious())
		{
			System.out.println(i.previous());
		}
		
	}
}



