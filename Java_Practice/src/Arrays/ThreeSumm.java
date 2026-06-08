package Arrays;

import java.util.*;

public class ThreeSumm {

    public static void main(String[] args) {
         int[] nums = { -1, 0, 1, 2, -1, -4 };

        // Call the method that finds all unique triplets summing to zero
        List<List<Integer>> result = findTriplets(nums);

        // Print the result — expected: [[-1, -1, 2], [-1, 0, 1]]
        System.out.println(result);
    }

    public static List<List<Integer>> findTriplets(int[] nums){

        List<List<Integer>> triplets = new ArrayList<>();

        Arrays.sort(nums);

        for(int firstIndex = 0; firstIndex < nums.length - 2; firstIndex++){

            boolean isDupOfPrev = firstIndex > 0 && nums[firstIndex] == nums[firstIndex - 1];

            if(isDupOfPrev){
                continue;
            }

            int firstNumber = nums[firstIndex];
            int targetForRemaining = -firstNumber;

            int lowIndex = firstIndex + 1;
            int highIndex = nums.length - 1;

            while(lowIndex < highIndex){
                int lowNumber = nums[lowIndex];
                int highNumber = nums[highIndex];

                int currentPairSum = lowNumber + highNumber;

                if(currentPairSum == targetForRemaining){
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

                else if(currentPairSum < targetForRemaining){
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
