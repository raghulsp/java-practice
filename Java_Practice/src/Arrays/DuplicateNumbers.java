package Arrays;

import java.util.*;

public class DuplicateNumbers {

    public static void main(String[] args) {
        int[] nums = {23, 45, 23, 12, 35, 67, 22, 12};
        // System.out.println(Arrays.toString(findDuplicates(nums).toArray()));
        findDuplicates(nums).stream().forEach(System.out::print);
        
        
    }

    public static List<Integer> findDuplicates (int[] arr){

        Set<Integer> seenNumbers = new HashSet<>();
        Set<Integer> duplicateSeen = new HashSet<>();

        for(int num : arr){
            if(seenNumbers.contains(num)){
                duplicateSeen.add(num);
            }
            else{
                seenNumbers.add(num);
            }
        }

        return new ArrayList<>(duplicateSeen);
    }

}
