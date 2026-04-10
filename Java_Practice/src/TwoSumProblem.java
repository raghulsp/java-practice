import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSumProblem {
    /*
     * Problem: Find two numbers in array that add up to target sum
     * Return indices of the two numbers
     * Each element can be used only once
     * Example: [2, 7, 11, 15] with target 9 -> [0, 1] (2 + 7 = 9)
     */

    public static int[] twoSum(int[] arr, int target) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            int complement = target - arr[i];

            if (map.containsKey(complement)) {
                return new int[] { map.get(complement), i };
            }

            map.put(arr[i], i);
        }

        return new int[] { -1, -1 }; // No solution found
    }

    public static void main(String[] args) {
        int[] arr1 = { 2, 7, 11, 15 };
        int target1 = 9;
        int[] result1 = twoSum(arr1, target1);
        System.out.println("Array: " + Arrays.toString(arr1));
        System.out.println("Target: " + target1);
        System.out.println("Indices: " + Arrays.toString(result1));
        System.out.println("Values: " + arr1[result1[0]] + " + " + arr1[result1[1]] + " = " + target1);

        int[] arr2 = { 3, 2, 4 };
        int target2 = 6;
        int[] result2 = twoSum(arr2, target2);
        System.out.println("\nArray: " + Arrays.toString(arr2));
        System.out.println("Target: " + target2);
        System.out.println("Indices: " + Arrays.toString(result2));
        System.out.println("Values: " + arr2[result2[0]] + " + " + arr2[result2[1]] + " = " + target2);

        int[] arr3 = { 1, 2, 3 };
        int target3 = 10;
        int[] result3 = twoSum(arr3, target3);
        System.out.println("\nArray: " + Arrays.toString(arr3));
        System.out.println("Target: " + target3);
        System.out.println("Result: " + Arrays.toString(result3) + " (no solution)");
    }
}
