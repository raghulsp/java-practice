package Exceptions;

import java.util.HashMap;
import java.util.Map;

public class ConcurrentModifExc {

    public static void main(String[] args) {
        Map<String, Integer> map = new HashMap<>();
        map.put("a", 1);
        map.put("b", 2);
        map.put("c", 3);
        map.put("d", 4);

        // This will throw ConcurrentModificationException
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getValue() % 2 == 0) {
                map.remove(entry.getKey());  // structural modification during iteration
            }
        }

        System.out.println(map);
    }

}
