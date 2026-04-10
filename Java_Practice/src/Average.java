public class Average {
    
    /**
     * Count elements that are strictly greater than the average of all previous elements.
     * Skip the first element (no previous elements to average).
     * 
     * @param arr array of positive integers
     * @return count of elements greater than their preceding average
     */
    public static int countGreaterThanAverage(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return 0;
        }
        
        int count = 0;
        double sum = arr[0]; // Start with first element
        
        // Start from index 1
        for (int i = 1; i < arr.length; i++) {
            // Calculate average of all elements before index i
            double average = sum / i;
            
            // Check if current element is strictly greater than average
            if (arr[i] > average) {
                count++;
            }
            
            // Add current element to sum for next iteration
            sum += arr[i];
        }
        
        return count;
    }
    
    public static void main(String[] args) {
        // Test case 1: [1, 2, 3, 4, 5]
        int[] arr1 = {1, 2, 3, 4, 5};
        System.out.println("Array: " + java.util.Arrays.toString(arr1));
        System.out.println("Count: " + countGreaterThanAverage(arr1));
        printDetails(arr1);
        System.out.println();
        
        // Test case 2: [10, 1, 5, 20]
        int[] arr2 = {10, 1, 5, 20};
        System.out.println("Array: " + java.util.Arrays.toString(arr2));
        System.out.println("Count: " + countGreaterThanAverage(arr2));
        printDetails(arr2);
        System.out.println();
        
        // Test case 3: [6, 5, 4, 3, 2, 1]
        int[] arr3 = {6, 5, 4, 3, 2, 1};
        System.out.println("Array: " + java.util.Arrays.toString(arr3));
        System.out.println("Count: " + countGreaterThanAverage(arr3));
        printDetails(arr3);
    }
    
    // Helper method to show step-by-step calculations
    static void printDetails(int[] arr) {
        if (arr == null || arr.length <= 1) {
            System.out.println("Skipped (single or empty array)");
            return;
        }
        
        System.out.println("Details:");
        double sum = arr[0];
        
        for (int i = 1; i < arr.length; i++) {
            double average = sum / i;
            boolean isGreater = arr[i] > average;
            System.out.printf("  Index %d: arr[%d]=%d, avg(previous)=%.2f, %d > %.2f? %s%n", 
                i, i, arr[i], average, arr[i], average, isGreater ? "YES" : "NO");
            sum += arr[i];
        }
    }
}
