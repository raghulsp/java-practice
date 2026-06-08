package Arrays;

public class MaxSubArraySum {

    public static void main(String[] args) {

        int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println(findMaxSubArraySum(nums));
        
    }

    public static int findMaxSubArraySum(int[] nums){

        int currentSum = nums[0];
        int maxSum = nums[0];

        for(int i = 1; i < nums.length; i++){
            int sumIfExtend = currentSum + nums[i];
            int sumIfRestart = nums[i];

            boolean shouldRestart = sumIfRestart > sumIfExtend;

            if(shouldRestart){
                currentSum = nums[i];
            }
            else{
                currentSum = currentSum + nums[i];
            }

            if(currentSum > maxSum){
                maxSum = currentSum;
            }
        }

        return maxSum;

    }

}
