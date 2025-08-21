package Collection;



	import java.util.ArrayList;
	import java.util.HashSet;
import java.util.TreeSet;

	public class C12 {
	public static void main(String[] args) {
		ArrayList a = new ArrayList();
		a.add(10);
		a.add(10.10);
		a.add(null);
		a.add(false);
		a.add(false);
		a.add(a);
		System.out.println("List"+a);
		
		HashSet h=new HashSet();
		h.add(10);
		h.add(10.10);
		h.add(null);
		h.add(false);
		h.add(false);
		h.add(a);
		System.out.println("hashet "+h);
		
		System.out.println(""+a.size());
		
		TreeSet t= new TreeSet();
		
	}
}

	
