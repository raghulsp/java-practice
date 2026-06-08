package Arrays;

import java.util.*;

public class SmallestMissingPositive {

    public static void main(String[] args){
        int[] nums = {1, 3, 5, 9, 24};
        System.out.println(findSmallest(nums));
    }


    public static int findSmallest(int[] arr){

        Set<Integer> positiveSeen = new HashSet<>();

        for(int num : arr){
            if(num > 0){
                    positiveSeen.add(num);
                }
            }
        

        int candidate = 1;

        while(true){
            if(!positiveSeen.contains(candidate)){
                return candidate;
            }
            candidate++;
        }
        
    }




}
