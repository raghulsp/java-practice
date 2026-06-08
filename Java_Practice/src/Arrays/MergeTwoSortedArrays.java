package Arrays;

import java.util.Arrays;

public class MergeTwoSortedArrays {

    public static void main(String[] args) {
        int[] firstArray = { 1, 3, 5, 7, 9 };
        int[] secondArray = { 2, 4, 6, 8, 10, 11};

        int[] mergedArray = mergeArrays(firstArray, secondArray);

        System.out.println(Arrays.toString(mergedArray));
    }

    public static int[] mergeArrays(int[] firstArray, int[] secondArray) {
        int[] mergedArray = new int[firstArray.length + secondArray.length];
        int firstIndex = 0;
        int secondIndex = 0;
        int mergeIndex = 0;

        while(firstIndex < firstArray.length && secondIndex < secondArray.length){

            int firstCandidate = firstArray[firstIndex];
            int secondCandidate = secondArray[secondIndex];

            if(firstCandidate <= secondCandidate){
                mergedArray[mergeIndex] = firstArray[firstIndex];
                firstIndex++;
            }
            else{
                mergedArray[mergeIndex] = secondArray[secondIndex];
                secondIndex++;
            }

            mergeIndex++;

        }

        while(firstIndex < firstArray.length){
            mergedArray[mergeIndex] = firstArray[firstIndex];
            firstIndex++;
            mergeIndex++;
        }

        while (secondIndex < secondArray.length) {
            mergedArray[mergeIndex] = secondArray[secondIndex];
            secondIndex++;
            mergeIndex++;
        }
            return mergedArray;
    }

}
