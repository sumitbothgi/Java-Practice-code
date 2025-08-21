package Collection;
//
//import java.util.ArrayList;
//
//public class AList 
//{
//	public static void main(String[] args) 
//	{
//	ArrayList name = new ArrayList();
//	name.add("sumit");
//	name.add("narayan");
//	name.add("mahesh");
//	System.out.println("Arra List : "+name);
//
//	name.add("prakash");
//	System.out.println("Arra List : "+name); //add in last
//	
//	name.add(2,"onkar");
//	System.out.println("Arra List : "+name); // add in second position
//	
//	//remove first element 
//	name.remove(1);
//	System.out.println("Arra List : "+name);
//	
//	//replace first element 
//	name.set(1, "Rohit");
//	System.out.println("Arra List : "+name);
//	
//	//Particular value or data display
//	System.out.println(name.get(0));
//	
//	//delete ALL data
//	name.clear();
//	System.out.println("Arra List : "+name);
//	
//	}
//
//}


import java.util.ArrayList;
class AList
{
	public static void main(String[] args)
	{
		ArrayList south = new ArrayList();
		south.add("Idli");
		south.add("Dosa");
		south.add("Uttap");
		System.out.println("South Disses List : " +south);
		System.out.println("=========================================");
		
		ArrayList mah = new ArrayList();
		mah.add("vada paw");
		mah.add("Pou bhaji");
		mah.add("puran poli");
		System.out.println("Maharasta Disses : " +mah);
		System.out.println("========================================");
		
		south.add("sambhar");
		System.out.println("updated South Disses List : " +south);
		south.add(0,"Sambhar");
		System.out.println("South Disses List : " +south);
		
		south.addAll(mah);
		System.out.println("South Disses List : " +south);

		mah.addAll(2,south);
		System.out.println("Maharasta Disses : " +mah);
		
		System.out.println("Search Object : "+south.contains("Idli"));
		System.out.println("Search Object : "+mah.containsAll(south));
		
		mah.remove(0);
		System.out.println("Maharasta Disses : " +mah);
		
		mah.remove("puran poli");
		System.out.println("Maharasta Disses : " +mah);
		
		mah.clear();
		System.out.println("Maharasta Disses : " +mah);


	}
}
