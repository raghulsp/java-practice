package Arrays;

import java.util.*;

public class TopKFrequentBucket {
    public static void main(String[] args) {
        int[] nums = { 1, 1, 1, 4, 4, 4, 4, 2, 2, 3 };
        int k = 2;

        // Call method to find the k most frequent elements using bucket sort
        int[] result = findTopKFreq(nums, k);

        // Print the result — expected: [1, 2]
        System.out.println(Arrays.toString(result));
    }
    
    public static int[] findTopKFreq(int[] nums, int k){
        int[] topK = new int[k];
        
        List<Integer>[] bucketsByFreq = new List[nums.length + 1];
        
        Map<Integer, Integer> freqMap = new HashMap<>();
        
        for(int num : nums){
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }
        
        for(Map.Entry<Integer, Integer> entry : freqMap.entrySet()){
            int number = entry.getKey();
            int frequency = entry.getValue();
            
            if(bucketsByFreq[frequency] == null){
                bucketsByFreq[frequency] = new ArrayList<>();
            }
            bucketsByFreq[frequency].add(number);
        }
        int count = 0;
        for(int freq = bucketsByFreq.length - 1; freq>=1 && count < k; freq--){
            if(bucketsByFreq[freq]==null){
                continue;
            }
            for(int number : bucketsByFreq[freq]){
                if(count==k){
                    break;
                }
                topK[count] = number;
                count++;
            }
        }
        
        return topK;
    }
}
