import java.util.Arrays;

public class BubbleSort1 {

    public static void main(String[] args) {
        int[] nums = { 54, 2, 53, 1, 47 };
        bubbleSort(nums);
        System.out.println(Arrays.toString(nums));
    }

    public static void bubbleSort(int[] nums) {

        int n = nums.length;

        for (int pass = 0; pass < n - 1; pass++) {
            boolean swappedInThisPass = false;

            for (int j = 0; j < n - 1 - pass; j++) {
                int current = nums[j];
                int next = nums[j + 1];

                boolean shouldSwap = current > next;

                if (shouldSwap) {
                    nums[j] = next;
                    nums[j + 1] = current;
                    swappedInThisPass = true;
                }
            }

            boolean alreadySorted = !swappedInThisPass;
            if (alreadySorted) {
                break;
            }
        }

    }

}
