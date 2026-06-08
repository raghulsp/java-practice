package Arrays;

public class SecondMaximum {

    public static void main(String[] args) {

        int[] nums = {2, 56, 34, 89, 38};
        System.out.println(findSecondMaximum(nums));
        
    }

    public static int findSecondMaximum(int[] nums){
        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        for(int i = 0; i < nums.length; i++){
            boolean isNewMax = nums[i] > max;
            boolean isNewSecondMax = nums[i] > secondMax && !isNewMax;

            if(isNewMax){
                secondMax = max;
                max = nums[i];
            }
            else if(isNewSecondMax){
                secondMax = nums[i];
            }
        }

        return secondMax;
    }

}
