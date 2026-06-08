package Arrays;

import java.util.*;


public class MostFreqCharacter {

    public static void main(String[] args) {

        int[] nums = {2, 1, 8, 8, 2, 8, 7, 2, 8, 2};
        findMostFrequentElement(nums);
        
    }

    public static void findMostFrequentElement(int[] nums){

        Map<Integer, Integer> freqMap = new HashMap<>();


        for(int i = 0; i < nums.length; i++){
            freqMap.put(nums[i] , freqMap.getOrDefault(nums[i], 0) + 1);
        }

        int maxFrequency = 0;
        List<Integer> result = new ArrayList<>();

        for(Map.Entry<Integer, Integer> entry : freqMap.entrySet()){

            int currentFrequency = entry.getValue();

            if(currentFrequency > maxFrequency){
                maxFrequency = currentFrequency;
                result.clear();
                result.add(entry.getKey());
            } else if(currentFrequency == maxFrequency){
                result.add(entry.getKey());
            }
        }

        System.out.println("Elements: " + result + " Max Freq: " + maxFrequency);
    }

}
