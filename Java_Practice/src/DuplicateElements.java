import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DuplicateElements {
    /*
     * Problem: Find all duplicate elements in an array
     * Each duplicate should be listed only once
     * Example: [1, 2, 2, 3, 4, 4, 4, 5] -> [2, 4]
     */

    public static List<Integer> findDuplicates(int[] arr) {
        Set<Integer> duplicates = new HashSet<>();
        Set<Integer> seen = new HashSet<>();

        for (int num : arr) {
            if (seen.contains(num)) {
                duplicates.add(num);
            } else {
                seen.add(num);
            }
        }

        return new ArrayList<>(duplicates);
    }

    public static void main(String[] args) {
        int[] arr1 = { 1, 2, 2, 3, 4, 4, 4, 5 };
        System.out.println("Array: ");
        for (int num : arr1)
            System.out.print(num + " ");
        System.out.println("\nDuplicate elements: " + findDuplicates(arr1));

        int[] arr2 = { 1, 1, 1, 1 };
        System.out.println("\nArray: ");
        for (int num : arr2)
            System.out.print(num + " ");
        System.out.println("\nDuplicate elements: " + findDuplicates(arr2));

        int[] arr3 = { 1, 2, 3, 4, 5 };
        System.out.println("\nArray: ");
        for (int num : arr3)
            System.out.print(num + " ");
        System.out.println("\nDuplicate elements: " + findDuplicates(arr3));

        int[] arr4 = { 5, 5, 2, 2, 3, 3, 1, 1, 4, 4 };
        System.out.println("\nArray: ");
        for (int num : arr4)
            System.out.print(num + " ");
        System.out.println("\nDuplicate elements: " + findDuplicates(arr4));
    }
}
