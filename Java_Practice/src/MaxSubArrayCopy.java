public class MaxSubArrayCopy {

    public static void main(String[] args) {

        System.out.println(findMaxSum(new int[] { -2, 1, -3, 4, -1, 2, 1, -5, 4 }));

    }

    public static int findMaxSum(int[] nums) {
        int currentSum = nums[0];
        int maxSum = nums[0];

        for (int i = 1; i < nums.length; i++) {
            int sumIfExtend = currentSum + nums[i];
            int sumIfRestart = nums[i];

            boolean shouldRestart = sumIfRestart > sumIfExtend;

            if (shouldRestart) {
                currentSum = sumIfRestart;
            } else {
                currentSum = sumIfExtend;
            }

            if (currentSum > maxSum) {
                maxSum = currentSum;
            }
        }
        return maxSum;
    }

}
