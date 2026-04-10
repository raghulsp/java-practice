import java.util.Arrays;
import java.util.Random;

public class QuickSortPr {

    public static void main(String[] args) {

        int[] nums = new int[10];

        Random random = new Random();
        for (int i = 0; i < nums.length; i++) {
            nums[i] = random.nextInt(10000);
        }

        System.out.println("Array before sorting: " + Arrays.toString(nums));

        quickSort(nums, 0, nums.length - 1);

        System.out.println("Array after sorting: " + Arrays.toString(nums));

    }

    public static void quickSort(int[] nums, int lowIndex, int highIndex) {

        if (lowIndex >= highIndex) {
            return;
        }

        int pivot = nums[highIndex];
        int leftPointer = lowIndex;
        int rightPointer = highIndex;

        while (leftPointer < rightPointer) {

            while (nums[leftPointer] <= pivot && leftPointer < rightPointer) {
                leftPointer++;
            }

            while (nums[rightPointer] >= pivot && leftPointer < rightPointer) {
                rightPointer--;
            }

            swap(nums, leftPointer, rightPointer);

        }

        swap(nums, leftPointer, highIndex);
        quickSort(nums, lowIndex, leftPointer - 1);
        quickSort(nums, leftPointer + 1, highIndex);

    }

    public static void swap(int nums[], int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

}
