//package Collection;
//
//import java.util.ArrayList;
//import java.util.Collections;
//
//public class Sorting {
//
//	public static void main(String[] args) {
//		ArrayList a = new ArrayList();
//		a.add(-250);
//		a.add(10);
//		a.add(5);
//		a.add(100);
//		System.out.println("Before sorting : "+a);
//		
//		Collections.sort(a);
//		System.out.println("after sorting in Ascandng order :" +a);
//		
//		Collections.reverse(a);
//		System.out.println("after sorting  in Descending order :" +a);
//
//	}
//
//}

package Collection;

import java.util.ArrayList;
import java.util.Collections;

public class Sorting {

	public static void main(String[] args) {
		// Use generics to specify the type of elements (Integer in this case)
		ArrayList<Integer> a = new ArrayList<>();
		a.add(-250);
		a.add(10);
		a.add(5);
		a.add(100);
		
		System.out.println("Before sorting : " + a);

		// Sort in ascending order using Collections.sort()
		Collections.sort(a);
		System.out.println("After sorting in ascending order: " + a);

		// Reverse the list to get descending order
		Collections.reverse(a);
		System.out.println("After sorting in descending order: " + a);
	}
}
  


   