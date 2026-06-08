package Arrays;

import java.util.*;

public class RotateArrayByKPositions {

    public static void main(String[] args) {
        int[] nums = {23, 12, 34, 19, 45, 89};
        int[] rotated = rotateRight(nums, 3);
        System.out.println(Arrays.toString(rotated));
    }

    public static int[] rotateRight(int[] arr, int k){

        int arrayLength = arr.length;

        int effectiveShift = k % arrayLength;

        int[] rotated = new int[arrayLength];

        for(int oldIndex = 0; oldIndex < arrayLength; oldIndex++){
            int newIndex = oldIndex + effectiveShift;

            boolean wrapsAroundAtEnd = newIndex >= arrayLength;

            if(wrapsAroundAtEnd){
                newIndex = newIndex - arrayLength;
            }

            rotated[newIndex] = arr[oldIndex];
        }

        return rotated;
        
    }

}
