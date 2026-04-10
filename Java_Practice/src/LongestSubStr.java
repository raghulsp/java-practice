import java.util.HashMap;
import java.util.Map;

public class LongestSubStr {

    public static int findLengthOfLongestSubstring(String s) {

        int startIndex = 0;
        int maxLength = 0;

        Map<Character, Integer> charIndex = new HashMap<>();

        for (int endIndex = 0; endIndex < s.length(); endIndex++) {

            if (charIndex.containsKey(s.charAt(endIndex))) {
                startIndex = Math.max(startIndex, charIndex.get(s.charAt(endIndex)) + 1);
            }

            charIndex.put(s.charAt(endIndex), endIndex);
            maxLength = Math.max(maxLength, endIndex - startIndex + 1);

        }

        return maxLength;

    }

    public static void main(String[] args) {
        System.out.println(findLengthOfLongestSubstring("abcabcd"));
    }

}
