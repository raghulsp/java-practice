import java.util.*;


public class LongestSubstri {



    public static void main(String[] args) {
    
        System.out.println(findLongest("abcabchifg"));
    }


    public static int findLongest(String s){

        int windowStart = 0;
        int maxLength = 0;

        Set<Character> charsInWindow = new HashSet<>();
        

        for(int windowEnd = 0; windowEnd < s.length(); windowEnd++){
            char incoming = s.charAt(windowEnd);
            boolean windowAlreadyHasIncoming = charsInWindow.contains(incoming);
            while(windowAlreadyHasIncoming){
                char outGoing = s.charAt(windowStart);
                charsInWindow.remove(outGoing);
                windowStart++;
                windowAlreadyHasIncoming = charsInWindow.contains(incoming);
            }
            charsInWindow.add(incoming);

            int currentWindowSize = windowEnd - windowStart + 1;
            
            if(currentWindowSize > maxLength){
                maxLength = currentWindowSize;
            }
        }


        return maxLength;

    }
}
