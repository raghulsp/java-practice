package Arrays;

public class KthLargestElement {

    public static void main(String[] args) {

        int[] nums = {98, 32, 105, 2, 88, 17};
        System.out.println(findKthLargestElement(nums, 4));
        
    }

    public static int findKthLargestElement(int[] nums, int k){

        for(int positionToFill = 0; positionToFill < k; positionToFill++){

            int largeIndex = positionToFill;

            for(int scanIndex = positionToFill + 1; scanIndex < nums.length; scanIndex++){
                boolean foundNewLargest = nums[scanIndex] > nums[largeIndex];

                if(foundNewLargest){
                    int temp = nums[scanIndex];
                    nums[scanIndex] = nums[largeIndex];
                    nums[largeIndex] = temp;
                }
            }

        }

        return nums[k - 1];

    }

}
