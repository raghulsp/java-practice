package Arrays;

import java.util.*;

public class ThreeSuum {

    public static void main(String[] args) {
        int[] nums = { 7 , -3, -4, -2, -5, 2 , -1, -1 , -5, -4, 9};
        List<List<Integer>> result = findTriplets(nums);
        System.out.println(result);

    }

    public static List<List<Integer>> findTriplets(int[] nums) {
        List<List<Integer>> triplets = new ArrayList<>();

        Arrays.sort(nums);

        for (int firstIndex = 0; firstIndex < nums.length - 2; firstIndex++) {
            boolean isDuplicate = firstIndex > 0 && nums[firstIndex] == nums[firstIndex - 1];

            if (isDuplicate) {
                continue;
            }

            int firstNumber = nums[firstIndex];

            int targetForRemainigTwo = -firstNumber;

            int lowIndex = firstIndex + 1;
            int highIndex = nums.length - 1;

            while (lowIndex < highIndex) {
                int lowNumber = nums[lowIndex];
                int highNumber = nums[highIndex];

                int currentPairSum = lowNumber + highNumber;

                boolean pairSumMatchedTarget = currentPairSum == targetForRemainigTwo;
                boolean pairSumIsTooSmall = currentPairSum < targetForRemainigTwo;

                if(pairSumMatchedTarget){
                    triplets.add(Arrays.asList(firstNumber, lowNumber, highNumber));

                    lowIndex++;
                    highIndex--;

                    while(lowIndex < highIndex && nums[lowIndex] == nums[lowIndex - 1]){
                        lowIndex++;
                    }

                    while(lowIndex < highIndex && nums[highIndex] == nums[highIndex + 1]){
                        highIndex--;
                    }
                }

                else if(pairSumIsTooSmall){
                    lowIndex++;
                }
                else{
                    highIndex--;
                }
            }
        }

        return triplets;
    }

}
