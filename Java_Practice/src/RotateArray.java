import java.util.Arrays;

public class RotateArray {
    /*
     * Problem: Rotate array to the right by k positions
     * Example: [1, 2, 3, 4, 5] rotated by 2 -> [4, 5, 1, 2, 3]
     */

    public static void rotateArray(int[] arr, int k) {
        if (arr.length == 0)
            return;

        k = k % arr.length; // Handle k > array length

        // Reverse entire array
        reverse(arr, 0, arr.length - 1);

        // Reverse first k elements
        reverse(arr, 0, k - 1);

        // Reverse remaining elements
        reverse(arr, k, arr.length - 1);
    }

    private static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    public static void main(String[] args) {
        int[] arr1 = { 1, 2, 3, 4, 5 };
        System.out.println("Original array: " + Arrays.toString(arr1));
        rotateArray(arr1, 2);
        System.out.println("After rotating by 2: " + Arrays.toString(arr1));

        int[] arr2 = { 1, 2, 3, 4, 5 };
        System.out.println("\nOriginal array: " + Arrays.toString(arr2));
        rotateArray(arr2, 7); // 7 % 5 = 2
        System.out.println("After rotating by 7: " + Arrays.toString(arr2));

        int[] arr3 = { 1, 2, 3, 4, 5 };
        System.out.println("\nOriginal array: " + Arrays.toString(arr3));
        rotateArray(arr3, 0);
        System.out.println("After rotating by 0: " + Arrays.toString(arr3));
    }
}
