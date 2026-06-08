package Arrays;

public class RemoveDuplicates {

    public static void main(String[] args) {
        
    int[] nums = {12, 12, 45, 45, 65, 78, 87, 93, 93};
    int newLength = removeDuplicates(nums);

    for(int i = 0; i < newLength; i++){
        System.out.println(nums[i]);
    }
}

    /* public static int removeDuplicates(int[] nums){

        int nextUniquePosition = 1;

        for(int scanIndex = 1; scanIndex < nums.length; scanIndex++ ){

            int lastUniqueValue = nums[nextUniquePosition - 1];
            int currentValue = nums[scanIndex];

            boolean isNewUniqueValue = currentValue != lastUniqueValue;

            if(isNewUniqueValue){
                nums[nextUniquePosition] = currentValue;
                nextUniquePosition++;
            }
            
        }

        return nextUniquePosition;
        
    } */
    

    public static int removeDuplicates(int[] nums){
        int nextUniquePosition = 1;

        for(int scanIndex = 0; scanIndex < nums.length; scanIndex++){
            int lastUniqueValue = nums[nextUniquePosition - 1];
            int currentValue = nums[scanIndex];

            boolean isNewUniqueValue = currentValue != lastUniqueValue;

            if(isNewUniqueValue){
                nums[nextUniquePosition] = currentValue;
                nextUniquePosition++;
            }
        }

        return nextUniquePosition;
    }









    }
