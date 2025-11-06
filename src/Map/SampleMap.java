package Map;

import java.util.HashMap;
import java.util.Map;

public class SampleMap {
    public static void main(String[] args) {
        Map<Integer, String> map = new HashMap<>();
        map.put(1, "Apple");
        map.put(2, "Banana");
        map.put(3, "Mango");
        System.out.println("Map elements: " + map);
    }
}
