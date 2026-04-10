import java.util.Arrays;

public class MergeSortedArrays {
    /*
     * Problem: Merge two sorted arrays into one sorted array
     * Example: [1, 3, 5] and [2, 4, 6] -> [1, 2, 3, 4, 5, 6]
     */

    public static int[] mergeSortedArrays(int[] arr1, int[] arr2) {
        int[] merged = new int[arr1.length + arr2.length];
        int i = 0, j = 0, k = 0;

        while (i < arr1.length && j < arr2.length) {
            if (arr1[i] <= arr2[j]) {
                merged[k++] = arr1[i++];
            } else {
                merged[k++] = arr2[j++];
            }
        }

        while (i < arr1.length) {
            merged[k++] = arr1[i++];
        }

        while (j < arr2.length) {
            merged[k++] = arr2[j++];
        }

        return merged;
    }

    public static void main(String[] args) {
        int[] arr1 = { 1, 3, 5, 7 };
        int[] arr2 = { 2, 4, 6, 8 };

        int[] result = mergeSortedArrays(arr1, arr2);
        System.out.println("Array 1: " + Arrays.toString(arr1));
        System.out.println("Array 2: " + Arrays.toString(arr2));
        System.out.println("Merged: " + Arrays.toString(result));

        int[] arr3 = { 1, 5, 9 };
        int[] arr4 = { 2, 3, 8, 13 };
        int[] result2 = mergeSortedArrays(arr3, arr4);
        System.out.println("\nArray 3: " + Arrays.toString(arr3));
        System.out.println("Array 4: " + Arrays.toString(arr4));
        System.out.println("Merged: " + Arrays.toString(result2));
    }
}
