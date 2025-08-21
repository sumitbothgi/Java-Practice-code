

package Collection;

import java.util.ArrayList;
import java.util.ListIterator;

public class C06 
{
    public static void main(String[] args) 
    {
        // Creating an ArrayList with generic type Object to store heterogeneous elements
        ArrayList<Object> a = new ArrayList<>();
        a.add(10);
        a.add('S');
        a.add("Sheela");
        a.add(100.10);
        a.add(true);

        // Using ListIterator for both forward and backward traversal
        System.out.println("======Forward direction======");
        ListIterator<Object> i = a.listIterator();
        
        while (i.hasNext())
        {
            System.out.println(i.next());
        }
        
        // This line would cause an exception as there are no more elements to iterate
        // System.out.println(i.next());

        System.out.println("=======Backward direction=======");
        while (i.hasPrevious())
        {
            System.out.println(i.previous());
        }
    }
}

