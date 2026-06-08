package Arrays;

import java.util.*;

public class AllPairsWithSum {

    public static void main(String[] args) {
        int[] nums = { 8, 2, 6, 1, 7, 4, 5, 5, 8, 3, 9 };
        List<int[]> pairs = findAllPairsWithTargetSum(nums, 10);
        for (int[] pair : pairs) {
            System.out.println(Arrays.toString(pair));
        }
    }

    public static List<int[]> findAllPairsWithTargetSum(int[] nums, int target) {

        List<int[]> pairs = new ArrayList<>();

        Arrays.sort(nums);

        int lowIndex = 0;
        int highIndex = nums.length - 1;

        while (lowIndex < highIndex) {
            int lowValue = nums[lowIndex];
            int highValue = nums[highIndex];

            int currentPairSum = lowValue + highValue;

            if (currentPairSum == target) {
                pairs.add(new int[] { lowValue, highValue });

                lowIndex++;
                highIndex--;

                while (lowIndex < highIndex && nums[lowIndex] == nums[lowIndex - 1]) {
                    lowIndex++;
                }

                while (lowIndex < highIndex && nums[highIndex] == nums[highIndex + 1]) {
                    highIndex--;
                }
            }

            else if (currentPairSum < target) {
                lowIndex++;
            } else {
                highIndex--;
            }
        }

        return pairs;
    }

}
