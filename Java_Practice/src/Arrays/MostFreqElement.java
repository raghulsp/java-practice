package Arrays;

import java.util.*;

public class MostFreqElement {

    public static void main(String[] args) {
        int[] nums = {2, 1, 8, 8, 2, 8, 7, 2, 8, 2};
        findMostFrequentElement(nums);
    }

    public static void findMostFrequentElement(int[] nums){
        int maxFrequency1 = 0;
        int element1 = 0;

        int maxFrequency2 = 0;
        int element2 = 0;
        Map<Integer, Integer> frqCount = new HashMap<>();

        for(int i = 0; i < nums.length; i++){
            frqCount.put(nums[i], frqCount.getOrDefault(nums[i], 0)+1);
        }

        for(Map.Entry<Integer, Integer> entry : frqCount.entrySet()){
            int currentFrequency = entry.getValue();
            if(currentFrequency > maxFrequency1){
                maxFrequency1 = currentFrequency;
                element1 = entry.getKey();
            }
            else if (currentFrequency == maxFrequency1) {
                maxFrequency2 = currentFrequency;
                element2 = entry.getKey();
            }
        }

        System.out.println("Element " +element1 + " has frequency of :" + maxFrequency1);
        System.out.println("Element " +element2 + " has frequency of :" + maxFrequency2);


    }

    

}
