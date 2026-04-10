public class BinarySearch {
    /*
     * Problem: Implement binary search algorithm
     * Works on sorted arrays only
     * Time Complexity: O(log n)
     * Example: Search for 7 in [1, 3, 5, 7, 9, 11] -> index 3
     */

    // public static int binarySearch(int[] arr, int target) {
    // int left = 0;
    // int right = arr.length - 1;

    // while (left <= right) {
    // int mid = (left + right) / 2;

    // if (arr[mid] == target) {
    // return mid;
    // } else if (arr[mid] < target) {
    // left = mid + 1;
    // } else {
    // right = mid - 1;
    // }
    // }

    // return -1; // Element not found
    // }

    public static int binarySearch(int[] arr, int target) {

        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {

            int mid = (left + right) / 2;

            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                left = mid + 1;

            } else {
                right = mid - 1;
            }

        }

        return -1;

    }

    public static void main(String[] args) {
        int[] arr = { 1, 3, 5, 7, 9, 11, 13, 15, 17, 19 };

        int[] targets = { 1, 7, 19, 20, 3 };

        System.out.println("Sorted Array: ");
        for (int num : arr)
            System.out.print(num + " ");
        System.out.println();

        for (int target : targets) {
            int index = binarySearch(arr, target);
            if (index != -1) {
                System.out.println("Element " + target + " found at index: " + index);
            } else {
                System.out.println("Element " + target + " not found");
            }
        }
    }
}
