package Collection;

import java.util.TreeSet;

public class Family {
public static void main(String[] args) {
	
	TreeSet t= new TreeSet();
	t.add("Revanappa");
	t.add("Bhagyavati");
	t.add("Shruti");
	t.add("Sumit");
	System.out.println("Ascending Order :"+t);
	System.out.println("Descending Order :" +t.descendingSet());
	System.out.println(t.remove("Sumit"));
	System.out.println(t);
	
}
}
