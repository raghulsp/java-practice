package Arrays;

public class KthSmallestElement {

    public static void main(String[] args) {
        int[] nums = { 34, 55, 23, 98, 7};
        int k = 3;
        System.out.println(findKthSmallestElement(nums, k));
    }

    public static int findKthSmallestElement(int[] nums, int k){
        

        for(int positionToFill = 0; positionToFill < k; positionToFill++){
            int smallestIndex = positionToFill;

            for(int scanIndex = positionToFill + 1; scanIndex < nums.length; scanIndex++){
                boolean foundNewSmallest = nums[scanIndex] < nums[smallestIndex];

                if(foundNewSmallest){
                    int temp = nums[scanIndex];
                    nums[scanIndex] = nums[smallestIndex];
                    nums[smallestIndex] = temp;
                }


            }
        }

        return nums[k-1];
    }

}
