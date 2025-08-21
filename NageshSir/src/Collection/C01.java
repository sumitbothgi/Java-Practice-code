package Collection;
import java.util.ArrayList;

public class C01 
{
public static void main(String[] args)
	{
	
	ArrayList arr =new ArrayList();
	arr.add(10);
	arr.add(20.2);
	arr.add('S');
	arr.add(null);
	arr.add(true);
	arr.add(false);
	arr.add("Sumit");
	arr.add(true);
	arr.add(arr);
	arr.add("Sumit");
	arr.add("Rahul");
	arr.add("mahesh");
	arr.add("heela");
	arr.add("shakila");
	arr.add("100");
	arr.add("mangu");
	arr.add("raju");
	arr.add("onkar");
	arr.add("tejas");
	arr.add("tejal");
	arr.add(1023.33);
	arr.add('s');
	arr.add("shubham");
	arr.add(null);
	arr.add("narayan");
	
	System.out.println("Array size: " +arr.size());
	System.out.println(arr);
	
	arr.remove(0);
	arr.removeLast();
	
	for(Object obj:arr)
	{
		System.out.println(obj);
	}
	if(arr.contains("sheela"))
	{
		arr.remove("sheela");
		System.out.println("sheela is remove form the list...");
	}
	else
	{
		arr.add("sheela");
		System.out.println("add sheela form the list successfuly...");
		System.out.println(arr);
	}
	//print one index by 
	System.out.println("\n Final list...");
	for(int i=0;i<arr.size();i++)
	{
		System.out.println("index wise printed array " +i+ ": " +arr.get(i));
	}
	
	}
}
