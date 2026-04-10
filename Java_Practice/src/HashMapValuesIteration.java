import java.util.*;
import java.util.stream.Collectors;

public class HashMapValuesIteration {
    public static void main(String[] args) {
        // Create and populate HashMap
        HashMap<String, Integer> studentScores = new HashMap<>();
        studentScores.put("Alice", 85);
        studentScores.put("Bob", 92);
        studentScores.put("Charlie", 78);
        studentScores.put("Diana", 95);
        studentScores.put("Eve", 88);

        // Get the Collection view of values
        Collection<Integer> scores = studentScores.values();

        System.out.println("=== Different Ways to Iterate Through values() ===\n");

        // Method 1: Enhanced for loop (for-each loop) - MOST COMMON
        System.out.println("1. Enhanced for loop (for-each):");
        for (Integer score : scores) {
            System.out.println("   Score: " + score);
        }
        System.out.println();

        // Method 2: Iterator - TRADITIONAL WAY
        System.out.println("2. Using Iterator:");
        Iterator<Integer> iterator = scores.iterator();
        while (iterator.hasNext()) {
            Integer score = iterator.next();
            System.out.println("   Score: " + score);
        }
        System.out.println();

        // Method 3: forEach() with Lambda - JAVA 8+ (MODERN WAY)
        System.out.println("3. forEach() with Lambda:");
        scores.forEach(score -> System.out.println("   Score: " + score));
        System.out.println();

        // Method 4: forEach() with Method Reference
        System.out.println("4. forEach() with Method Reference:");
        scores.forEach(System.out::println);
        System.out.println();

        // Method 5: Stream API - For complex operations
        System.out.println("5. Stream API:");
        scores.stream().forEach(score -> System.out.println("   Score: " + score));
        System.out.println();

        // Method 6: Converting to Array and iterating
        System.out.println("6. Convert to Array and iterate:");
        Integer[] scoresArray = scores.toArray(new Integer[0]);
        for (int i = 0; i < scoresArray.length; i++) {
            System.out.println("   Score[" + i + "]: " + scoresArray[i]);
        }
        System.out.println();

        // Practical Examples with operations
        System.out.println("=== Practical Examples ===\n");

        // Example 1: Calculate sum of all values
        System.out.println("Example 1: Sum of all scores using for-each:");
        int sum = 0;
        for (Integer score : scores) {
            sum += score;
        }
        System.out.println("   Total: " + sum);
        System.out.println();

        // Example 2: Find maximum value
        System.out.println("Example 2: Find maximum score:");
        int max = Integer.MIN_VALUE;
        for (Integer score : scores) {
            if (score > max) {
                max = score;
            }
        }
        System.out.println("   Maximum: " + max);
        System.out.println();

        // Example 3: Using Stream for sum (more concise)
        System.out.println("Example 3: Sum using Stream:");
        int streamSum = scores.stream().mapToInt(Integer::intValue).sum();
        System.out.println("   Total: " + streamSum);
        System.out.println();

        // Example 4: Filter and collect (scores above 85)
        System.out.println("Example 4: Filter scores > 85 using Stream:");
        List<Integer> highScores = scores.stream()
                .filter(score -> score > 85)
                .collect(Collectors.toList());
        System.out.println("   High scores: " + highScores);
        System.out.println();

        // Example 5: Count values meeting a condition
        System.out.println("Example 5: Count scores >= 90:");
        long count = scores.stream()
                .filter(score -> score >= 90)
                .count();
        System.out.println("   Count: " + count);
        System.out.println();

        // Example 6: Removing elements while iterating (MUST use Iterator)
        System.out.println("Example 6: Remove scores < 80 (using Iterator):");
        System.out.println("   Before removal: " + studentScores);
        Iterator<Integer> removeIterator = scores.iterator();
        while (removeIterator.hasNext()) {
            Integer score = removeIterator.next();
            if (score < 80) {
                removeIterator.remove(); // Safe removal during iteration
            }
        }
        System.out.println("   After removal: " + studentScores);
        System.out.println();

        // Example 7: Check if any value meets condition
        System.out.println("Example 7: Check if any score is 100:");
        boolean hasHundred = scores.stream().anyMatch(score -> score == 100);
        System.out.println("   Has 100: " + hasHundred);
        System.out.println();

        // Example 8: Check if all values meet condition
        System.out.println("Example 8: Check if all scores >= 80:");
        boolean allAbove80 = scores.stream().allMatch(score -> score >= 80);
        System.out.println("   All >= 80: " + allAbove80);
    }
}
