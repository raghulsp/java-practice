import java.util.*;
import java.util.function.BiFunction;

public class HashMapMethodsDemo {
   public static void main(String[] args) {
      System.out.println("=== HashMap Methods Demonstration ===\n");

      // Creating a HashMap
      HashMap<String, Integer> studentScores = new HashMap<>();

      // 1. put(K key, V value) - Associates the specified value with the specified
      // key
      System.out.println("1. put() - Adding key-value pairs:");
      studentScores.put("Alice", 85);
      studentScores.put("Bob", 92);
      studentScores.put("Charlie", 78);
      studentScores.put("Diana", 95);
      System.out.println("   Map after put: " + studentScores);
      System.out.println();

      // 2. size() - Returns the number of key-value mappings
      System.out.println("2. size() - Number of entries:");
      System.out.println("   Size: " + studentScores.size());
      System.out.println();

      // 3. isEmpty() - Returns true if map contains no key-value mappings
      System.out.println("3. isEmpty() - Check if map is empty:");
      System.out.println("   Is empty: " + studentScores.isEmpty());
      System.out.println();

      // 4. get(Object key) - Returns the value to which the specified key is mapped
      System.out.println("4. get() - Retrieve value for a key:");
      System.out.println("   Alice's score: " + studentScores.get("Alice"));
      System.out.println("   Non-existent key: " + studentScores.get("Eve"));
      System.out.println();

      // 5. getOrDefault(Object key, V defaultValue) - Returns value or default if key
      // not found
      System.out.println("5. getOrDefault() - Get value or default:");
      System.out.println("   Alice's score: " + studentScores.getOrDefault("Alice", 0));
      System.out.println("   Eve's score (default): " + studentScores.getOrDefault("Eve", 0));
      System.out.println();

      // 6. containsKey(Object key) - Returns true if map contains the specified key
      System.out.println("6. containsKey() - Check if key exists:");
      System.out.println("   Contains 'Bob': " + studentScores.containsKey("Bob"));
      System.out.println("   Contains 'Eve': " + studentScores.containsKey("Eve"));
      System.out.println();

      // 7. containsValue(Object value) - Returns true if map contains the specified
      // value
      System.out.println("7. containsValue() - Check if value exists:");
      System.out.println("   Contains score 92: " + studentScores.containsValue(92));
      System.out.println("   Contains score 100: " + studentScores.containsValue(100));
      System.out.println();

      // 8. putIfAbsent(K key, V value) - Puts if key is not already present
      System.out.println("8. putIfAbsent() - Add only if key absent:");
      System.out.println("   Adding Eve: " + studentScores.putIfAbsent("Eve", 88));
      System.out.println("   Adding Alice (already exists): " + studentScores.putIfAbsent("Alice", 90));
      System.out.println("   Map: " + studentScores);
      System.out.println();

      // 9. keySet() - Returns a Set view of the keys
      System.out.println("9. keySet() - Get all keys:");
      Set<String> keys = studentScores.keySet();
      System.out.println("   Keys: " + keys);
      System.out.println();

      // 10. values() - Returns a Collection view of the values
      System.out.println("10. values() - Get all values:");
      Collection<Integer> values = studentScores.values();
      List<Integer> vals = new ArrayList<>(values);
      System.out.println("    Values: " + values);
      System.out.println();

      // 11. entrySet() - Returns a Set view of the mappings (key-value pairs)
      System.out.println("11. entrySet() - Get all entries:");
      Set<Map.Entry<String, Integer>> entries = studentScores.entrySet();
      for (Map.Entry<String, Integer> entry : entries) {
         System.out.println("    " + entry.getKey() + " -> " + entry.getValue());
      }
      System.out.println();

      // 12. forEach(BiConsumer action) - Performs action for each entry
      System.out.println("12. forEach() - Perform action on each entry:");
      studentScores.forEach((key, value) -> System.out.println("    " + key + " scored " + value));
      System.out.println();

      // 13. replace(K key, V value) - Replaces value for the specified key
      System.out.println("13. replace() - Replace value for existing key:");
      Integer oldScore = studentScores.replace("Charlie", 82);
      System.out.println("    Charlie's old score: " + oldScore);
      System.out.println("    Charlie's new score: " + studentScores.get("Charlie"));
      System.out.println();

      // 14. replace(K key, V oldValue, V newValue) - Replaces only if currently
      // mapped to oldValue
      System.out.println("14. replace(conditional) - Replace if old value matches:");
      boolean replaced = studentScores.replace("Bob", 92, 94);
      System.out.println("    Replaced Bob's 92 with 94: " + replaced);
      boolean notReplaced = studentScores.replace("Bob", 92, 96);
      System.out.println("    Replaced Bob's 92 with 96: " + notReplaced);
      System.out.println("    Bob's current score: " + studentScores.get("Bob"));
      System.out.println();

      // 15. computeIfAbsent(K key, Function mappingFunction) - Compute value if key
      // is absent
      System.out.println("15. computeIfAbsent() - Compute and add if key absent:");
      Integer frankScore = studentScores.computeIfAbsent("Frank", k -> k.length() * 10);
      System.out.println("    Frank's computed score: " + frankScore);
      Integer aliceScore = studentScores.computeIfAbsent("Alice", k -> k.length() * 10);
      System.out.println("    Alice's score (already exists): " + aliceScore);
      System.out.println("    Map: " + studentScores);
      System.out.println();

      // 16. computeIfPresent(K key, BiFunction remappingFunction) - Compute if key is
      // present
      System.out.println("16. computeIfPresent() - Compute new value if key present:");
      Integer updated = studentScores.computeIfPresent("Alice", (k, v) -> v + 5);
      System.out.println("    Alice's updated score: " + updated);
      Integer notUpdated = studentScores.computeIfPresent("Grace", (k, v) -> v + 5);
      System.out.println("    Grace's score (key absent): " + notUpdated);
      System.out.println();

      // 17. compute(K key, BiFunction remappingFunction) - Compute mapping for key
      System.out.println("17. compute() - Compute mapping (works for present and absent keys):");
      Integer henryScore = studentScores.compute("Henry", (k, v) -> (v == null) ? 80 : v + 10);
      System.out.println("    Henry's computed score: " + henryScore);
      Integer bobUpdated = studentScores.compute("Bob", (k, v) -> (v == null) ? 80 : v + 6);
      System.out.println("    Bob's updated score: " + bobUpdated);
      System.out.println();

      // 18. merge(K key, V value, BiFunction remappingFunction) - Merges values
      System.out.println("18. merge() - Merge value with existing or add new:");
      Integer dianaMerged = studentScores.merge("Diana", 5, (oldVal, newVal) -> oldVal + newVal);
      System.out.println("    Diana's merged score: " + dianaMerged);
      Integer isabelMerged = studentScores.merge("Isabel", 88, (oldVal, newVal) -> oldVal + newVal);
      System.out.println("    Isabel's merged score: " + isabelMerged);
      System.out.println("    Map: " + studentScores);
      System.out.println();

      // 19. replaceAll(BiFunction function) - Replaces all entry values
      System.out.println("19. replaceAll() - Apply function to all values:");
      System.out.println("    Before bonus: " + studentScores);
      studentScores.replaceAll((k, v) -> v + 2); // Adding 2 bonus points to everyone
      System.out.println("    After +2 bonus: " + studentScores);
      System.out.println();

      // 20. putAll(Map m) - Copies all mappings from specified map
      System.out.println("20. putAll() - Copy mappings from another map:");
      HashMap<String, Integer> newStudents = new HashMap<>();
      newStudents.put("Jack", 89);
      newStudents.put("Kate", 93);
      studentScores.putAll(newStudents);
      System.out.println("    Map after putAll: " + studentScores);
      System.out.println();

      // 21. remove(Object key) - Removes the mapping for the specified key
      System.out.println("21. remove() - Remove mapping by key:");
      Integer removedScore = studentScores.remove("Henry");
      System.out.println("    Removed Henry's score: " + removedScore);
      System.out.println("    Map: " + studentScores);
      System.out.println();

      // 22. remove(Object key, Object value) - Removes only if key maps to specified
      // value
      System.out.println("22. remove(conditional) - Remove if key-value matches:");
      boolean removed = studentScores.remove("Jack", 89);
      System.out.println("    Removed Jack with score 89: " + removed);
      boolean notRemoved = studentScores.remove("Kate", 90);
      System.out.println("    Removed Kate with score 90: " + notRemoved);
      System.out.println("    Map: " + studentScores);
      System.out.println();

      // 23. clone() - Returns a shallow copy of the HashMap
      System.out.println("23. clone() - Create shallow copy:");
      @SuppressWarnings("unchecked")
      HashMap<String, Integer> clonedMap = (HashMap<String, Integer>) studentScores.clone();
      System.out.println("    Original: " + studentScores);
      System.out.println("    Cloned: " + clonedMap);
      clonedMap.put("Lily", 96);
      System.out.println("    After modifying clone: " + clonedMap);
      System.out.println("    Original unchanged: " + studentScores);
      System.out.println();

      // 24. clear() - Removes all mappings from the map
      System.out.println("24. clear() - Remove all mappings:");
      System.out.println("    Before clear - Size: " + clonedMap.size());
      clonedMap.clear();
      System.out.println("    After clear - Size: " + clonedMap.size());
      System.out.println("    Is empty: " + clonedMap.isEmpty());
      System.out.println();

      System.out.println("=== Final Map State ===");
      System.out.println(studentScores);
   }
}
