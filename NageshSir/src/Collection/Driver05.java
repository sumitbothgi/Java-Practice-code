//write java program to add 20 object into ArrayList(Heterogeneious)
//1)remove last object & first object then object 
//print  all the object one by one 
//2)for each loop and get index
//3)check weather sheela is present in arrayList or not
// if yes, remove sheela
// else 
// then add sheela


package Collection;

import java.util.ArrayList;

public class Driver05 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList arr =new ArrayList();
		
		arr.add(10);
		arr.add(20.2);
		arr.add('S');
		arr.add(null);
		arr.add(true);
		arr.add(false);
		arr.add("Sumit");
		arr.add(true);
		arr.add(true);
		arr.add("Sumit");
		arr.add(arr);
		arr.add(null);
		arr.add("sheela");
		arr.add("shakila");
		arr.add('c');
		arr.add(true);
		arr.add(10.10);
		arr.add(10);
		arr.add("HELO");
		arr.add(3.14);
		
		
		System.out.println("Array size: " +arr.size());
		System.out.println(arr);
		System.out.println();
		
		//remove first and last object 
		arr.remove(0); // first object remove
		arr.remove(arr.size()-1); // last object remove
		
		//print the all object 
		System.out.println("array remove first and last object:"+arr);
		
		
		
		//for each loop access for objcet
		int index = 0;
		
		for(Object obj:arr)
		{
			System.out.println("index: +index+ : "+obj);
		}
		
		//check sheela is present ,if sheela is present 
		//remove sheela
		
		if(arr.contains("sheela"))
		{
			arr.remove("sheela");
			System.out.println("\n\n sheela \\ was present & remove");
		}
		else 
		{
			arr.add("Sheela");
			System.out.println("\n\n sheela \\ was not present and added...");
			
		}
		//final arr
		System.out.println("\n final List :"+arr);
		for(int i=0;i<arr.size();i++)
		{
			System.out.println("Index : +i +i :" +arr.get(i));
		}
	}

}
