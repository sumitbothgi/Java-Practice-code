package Collection;

import java.util.TreeMap;
import java.util.Map.Entry;

public class Tmap {

	public static void main(String[] args) {
		TreeMap<Integer, String> t = new TreeMap<>();
		t.put(1, "Raam");
		t.put(2, "Shaam");
		t.put(3, "Khrishna");
		t.put(4, "Shiv");
		t.put(5, "Vishnu");
		t.put(6, "apple");
		t.put(7, "banana");
		
		//print all the entries
		 for (Entry<Integer, String> e : t.entrySet()) 
		 {
	            System.out.println("Key : " + e.getKey() + ", Value: " + e.getValue());
		 }
		 //remove atleast two entries
		 t.remove(6); //remove elements key wise
		 t.remove(7);//if not follows rules exception occures 
		 System.out.println("Elements remove successfuly key 6 and 7...");
		 
		 //print all the items 
		 System.out.println();
		 for (Entry<Integer, String> e : t.entrySet()) 
		 {
	            System.out.println("Key : " + e.getKey() + ", Value: " + e.getValue());
		 }
		 
	}

}
