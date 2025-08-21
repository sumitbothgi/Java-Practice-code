package Exception;
import java.util.*;
public class E3 
{
	public static void main(String[] args) 
	{
	System.out.println("Program start");
	
	TreeSet t=new TreeSet();
	t.add(9);
	try {
	t.add('s');
	}
	catch(ClassCastException ref)
	{
		System.out.println("Macha it is homogeneous ");
	}
	t.add(100);
	t.add(5);
	System.out.println("program ends");
	}
}
