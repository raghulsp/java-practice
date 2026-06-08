package Arrays;

import java.util.*;

public class MaxLengthWithoutRepeatChars {

    public static void main(String[] args) {

        String s = "abcdaefabg";

        System.out.println(findMaxLengthWithoutRepeatChars(s));
        
    }

    public static int findMaxLengthWithoutRepeatChars(String s){

        int windowStart = 0;

        int maxLength = 0;

        Set<Character> charsInWindow = new HashSet<>();

        for(int windowEnd = 0; windowEnd < s.length(); windowEnd++){

            char incoming = s.charAt(windowEnd);

            boolean windowAlreadyHasIncoming = charsInWindow.contains(incoming);

            while(windowAlreadyHasIncoming){
                char outgoing = s.charAt(windowStart);
                charsInWindow.remove(outgoing);
                windowStart++;
                windowAlreadyHasIncoming = charsInWindow.contains(incoming);
            }

            charsInWindow.add(incoming);

            int currentWindowLength = windowEnd - windowStart + 1;

            if(currentWindowLength > maxLength){
                maxLength = currentWindowLength;
            }

        }

        return maxLength;
        
    }

}
