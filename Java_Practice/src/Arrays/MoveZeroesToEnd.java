package Arrays;

import java.util.*;

public class MoveZeroesToEnd {

    public static void main(String[] args) {

        int[] nums = {0, 87, 0, 23, 0, 0, 12};

        moveZeroesToEnd(nums);

        System.out.println(Arrays.toString(nums));
        
    }

    public static void moveZeroesToEnd(int[] nums){
        int nextNonZeroPosition = 0;

        for(int i = 0; i < nums.length; i++){

            if(nums[i] != 0){
                int temp = nums[i];
                nums[i] = nums[nextNonZeroPosition];
                nums[nextNonZeroPosition] = temp;

                nextNonZeroPosition++;
            }

        }
    }

}
