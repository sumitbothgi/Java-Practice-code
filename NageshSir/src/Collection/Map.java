package Collection;

import java.util.HashMap;
import java.util.Map.Entry;

public class Map {

    public static void main(String[] args) {
        HashMap<Integer, String> m = new HashMap<>();
        m.put(1, "apple");
        m.put(2, "banana");
        m.put(3, "cherry");
        m.put(4, "Fig");
        m.put(5, "grap");
        m.put(6, "honeydrew");
        m.put(7, "Elderberry");
        m.put(8, "jackfruit");
        m.put(9, "Indian Fig");
        m.put(10, "date");

        for (Entry<Integer, String> e : m.entrySet()) {
            System.out.println("Key : " + e.getKey() + ", Value: " + e.getValue());
        }
    }
}
