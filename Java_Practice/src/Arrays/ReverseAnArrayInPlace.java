package Arrays;

import java.util.*;

public class ReverseAnArrayInPlace {
    public static void main(String[] args) {
        int[] arr = {23, 15, 66, 18, 40};
        reverseArray(arr);
        System.out.println(Arrays.toString(arr));
    }

    public static void reverseArray(int[] nums){
        int lowIndex = 0;
        int highIndex = nums.length - 1;

        while(lowIndex < highIndex){
            int lowValue = nums[lowIndex];
            int highValue = nums[highIndex];

            nums[lowIndex] = highValue;
            nums[highIndex] = lowValue;

            lowIndex++;
            highIndex--;
        }
    }
}
