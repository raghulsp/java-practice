package Arrays;

import java.util.HashMap;
import java.util.Map;

public class PairsAndLeftOvers {

    public static void main(String[] args) {
        // Test input — contains numbers with both even and odd frequencies
        int[] nums = { 1, 3, 2, 1, 3, 2, 2 };

        // Call the method that counts pairs and leftover integers
        int[] result = numberOfPairs(nums);

        // Print the result — expected: [3, 1]
        // Three pairs (two 1s, two 3s, two 2s) and one leftover (the third 2)
        System.out.println(result[0] + " " + result[1]);
    }

    public static int[] numberOfPairs(int[] nums) {
        // This map will store how many times each number appears in the array
        // Key = the number itself, Value = its count
        Map<Integer, Integer> frequencyMap = new HashMap<>();

        // Walk through every number in the input array to build the frequency map
        for (int i = 0; i < nums.length; i++) {
            // Read the current number into a named variable for readability
            int currentNumber = nums[i];

            // Look up its existing count, defaulting to 0 if we haven't seen it yet
            // int existingCount = frequencyMap.getOrDefault(currentNumber, 0);

            // // Increment the count and store it back into the map
            // int updatedCount = existingCount + 1;
            frequencyMap.put(currentNumber, frequencyMap.getOrDefault(currentNumber, 0)+1);
        }

        // These accumulators will hold the totals across all distinct numbers
        int totalPairs = 0;
        int totalLeftovers = 0;

        // Go through each distinct number's frequency to tally pairs and leftovers
        for (int count : frequencyMap.values()) {
            // Each pair uses two occurrences, so integer-divide by 2
            // Example: count = 5 → 2 pairs (with 1 left over)
            int pairsFromThisNumber = count / 2;

            // Whatever doesn't pair up is the remainder (always 0 or 1)
            // Example: count = 5 → 1 leftover; count = 4 → 0 leftovers
            int leftoverFromThisNumber = count % 2;

            // Add this number's contribution to the running totals
            totalPairs = totalPairs + pairsFromThisNumber;
            totalLeftovers = totalLeftovers + leftoverFromThisNumber;
        }

        // Build the result array in the required order: [pairs, leftovers]
        int[] answer = new int[2];
        answer[0] = totalPairs;
        answer[1] = totalLeftovers;

        // Return the final answer
        return answer;
    }
}