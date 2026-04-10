import java.util.Arrays;
import java.util.Random;

public class Quicksort {

    public static void main(String[] args) {

        int nums[] = new int[100];

        Random random = new Random();

        for (int i = 0; i < nums.length; i++) {

            nums[i] = random.nextInt(10000);
        }

        System.out.println(Arrays.toString(nums));

        quickSort(nums);

        System.out.println(Arrays.toString(nums));

    }

    public static void quickSort(int[] nums) {
        quickSort(nums, 0, nums.length - 1);
    }

    public static void quickSort(int nums[], int lowIndex, int highIndex) {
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

    public static void swap(int nums[], int a, int b) {
        int temp = nums[a];
        nums[a] = nums[b];
        nums[b] = temp;
    }

}
