public class MaximumSumSubarray {
    /*
     * Problem: Find the contiguous subarray with the largest sum (Kadane's
     * Algorithm)
     * Example: [-2, 1, -3, 4, -1, 2, 1, -5, 4] -> 6 (subarray [4, -1, 2, 1])
     */

    // Inner class to hold both sum and subarray
    static class MaxSubarrayResult {
        int sum;
        int[] subarray;
        int startIndex;
        int endIndex;

        MaxSubarrayResult(int sum, int[] subarray, int startIndex, int endIndex) {
            this.sum = sum;
            this.subarray = subarray;
            this.startIndex = startIndex;
            this.endIndex = endIndex;
        }
    }

    public static int maxSubarraySum(int[] arr) {
        int maxCurrent = arr[0];
        int maxGlobal = arr[0];

        for (int i = 1; i < arr.length; i++) {
            maxCurrent = Math.max(arr[i], maxCurrent + arr[i]);
            if (maxCurrent > maxGlobal) {
                maxGlobal = maxCurrent;
            }
        }

        return maxGlobal;
    }

    // Enhanced method to return both sum and subarray elements
    public static MaxSubarrayResult maxSubarraySumWithElements(int[] arr) {
        int maxCurrent = arr[0];
        int maxGlobal = arr[0];

        int tempStart = 0; // Track potential subarray start
        int maxStart = 0; // Start of maximum subarray
        int maxEnd = 0; // End of maximum subarray

        for (int i = 1; i < arr.length; i++) {
            // If arr[i] is greater than sum, start new subarray
            if (arr[i] > maxCurrent + arr[i]) {
                maxCurrent = arr[i];
                tempStart = i;
            } else {
                maxCurrent = maxCurrent + arr[i];
            }

            // Update global maximum and track indices
            if (maxCurrent > maxGlobal) {
                maxGlobal = maxCurrent;
                maxStart = tempStart;
                maxEnd = i;
            }
        }

        // Extract subarray elements
        int[] subarray = new int[maxEnd - maxStart + 1];
        for (int i = maxStart; i <= maxEnd; i++) {
            subarray[i - maxStart] = arr[i];
        }

        return new MaxSubarrayResult(maxGlobal, subarray, maxStart, maxEnd);
    }

    public static void main(String[] args) {
        int[] arr1 = { -2, 1, -3, 4, -1, 2, 1, -5, 4 };
        System.out.println("Array: ");
        for (int num : arr1)
            System.out.print(num + " ");
        System.out.println("\nMaximum subarray sum: " + maxSubarraySum(arr1));

        MaxSubarrayResult result1 = maxSubarraySumWithElements(arr1);
        System.out.println("Subarray elements (indices " + result1.startIndex + "-" + result1.endIndex + "): ");
        for (int num : result1.subarray)
            System.out.print(num + " ");
        System.out.println();

        int[] arr2 = { 5, -3, 5 };
        System.out.println("\nArray: ");
        for (int num : arr2)
            System.out.print(num + " ");
        System.out.println("\nMaximum subarray sum: " + maxSubarraySum(arr2));

        MaxSubarrayResult result2 = maxSubarraySumWithElements(arr2);
        System.out.println("Subarray elements (indices " + result2.startIndex + "-" + result2.endIndex + "): ");
        for (int num : result2.subarray)
            System.out.print(num + " ");
        System.out.println();

        int[] arr3 = { -1, -2, -3, -4 };
        System.out.println("\nArray: ");
        for (int num : arr3)
            System.out.print(num + " ");
        System.out.println("\nMaximum subarray sum: " + maxSubarraySum(arr3));

        MaxSubarrayResult result3 = maxSubarraySumWithElements(arr3);
        System.out.println("Subarray elements (indices " + result3.startIndex + "-" + result3.endIndex + "): ");
        for (int num : result3.subarray)
            System.out.print(num + " ");
        System.out.println();
    }
}
