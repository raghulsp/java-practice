package Exceptions;

import java.util.LinkedHashMap;
import java.util.Map;

public class LastElementGotcha {
    public static void main(String[] args) {
        // LinkedHashMap so iteration order is predictable: a, b, c, d
        Map<String, Integer> map = new LinkedHashMap<>();
        map.put("a", 1);
        map.put("b", 2);
        map.put("c", 3);
        map.put("d", 4);  // last element

        // Case 1: remove the LAST element during iteration
        try {
            for (Map.Entry<String, Integer> entry : map.entrySet()) {
                System.out.println("Visiting: " + entry);
                if (entry.getKey().equals("d")) {
                    map.remove(entry.getKey());
                }
            }
            System.out.println("Loop finished cleanly. Map = " + map);
        } catch (Exception e) {
            System.out.println("Caught: " + e.getClass().getSimpleName());
        }

        // Case 2: remove a MIDDLE element during iteration
        Map<String, Integer> map2 = new LinkedHashMap<>(map);
        map2.put("d", 4);
        try {
            for (Map.Entry<String, Integer> entry : map2.entrySet()) {
                System.out.println("Visiting: " + entry);
                if (entry.getKey().equals("b")) {
                    map2.remove(entry.getKey());
                }
            }
        } catch (Exception e) {
            System.out.println("Caught: " + e.getClass().getSimpleName());
        }
    }
}