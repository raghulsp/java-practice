public class SecondLargestElement {
    /*
     * Problem: Find the second largest element in array
     * Example: [12, 35, 1, 10, 34, 1] -> 34
     * Time Complexity: O(n)
     */

    public static int findSecondLargest(int[] arr) {
        if (arr.length < 2) {
            throw new IllegalArgumentException("Array must have at least 2 elements");
        }

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > largest) {
                secondLargest = largest;
                largest = num;
            } else if (num > secondLargest && num != largest) {
                secondLargest = num;
            }
        }

        if (secondLargest == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("No second largest element found");
        }

        return secondLargest;
    }

    public static void main(String[] args) {
        int[] arr1 = { 12, 35, 1, 10, 34, 1 };
        System.out.println("Array: ");
        for (int num : arr1)
            System.out.print(num + " ");
        System.out.println("\nSecond Largest: " + findSecondLargest(arr1));

        int[] arr2 = { 10, 5, 8, 12, 9 };
        System.out.println("\nArray: ");
        for (int num : arr2)
            System.out.print(num + " ");
        System.out.println("\nSecond Largest: " + findSecondLargest(arr2));

        int[] arr3 = { 100, 100, 100 };
        System.out.println("\nArray: ");
        for (int num : arr3)
            System.out.print(num + " ");
        try {
            System.out.println("\nSecond Largest: " + findSecondLargest(arr3));
        } catch (IllegalArgumentException e) {
            System.out.println("\nError: " + e.getMessage());
        }
    }
}
