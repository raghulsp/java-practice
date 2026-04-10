import java.util.HashMap;
import java.util.Map;

public class LongestSubstring {
    /*
     * Problem: Find the longest substring without repeating characters
     * Example: "abcabcbb" -> 3 ("abc")
     * Example: "bbbbb" -> 1 ("b")
     * Example: "pwwkew" -> 3 ("wke")
     */

    public static int lengthOfLongestSubstring(String str) {
        Map<Character, Integer> charIndex = new HashMap<>();
        int maxLength = 0;
        int startIndex = 0;

        for (int endIndex = 0; endIndex < str.length(); endIndex++) {
            char currentChar = str.charAt(endIndex);

            if (charIndex.containsKey(currentChar)) {
                startIndex = Math.max(startIndex, charIndex.get(currentChar) + 1);
            }

            charIndex.put(currentChar, endIndex);
            maxLength = Math.max(maxLength, endIndex - startIndex + 1);
        }

        return maxLength;
    }

    public static void main(String[] args) {
        String[] testStrings = { "abcabcbb", "bbbbb", "pwwkew", "au", "dvdf" };

        for (String str : testStrings) {
            System.out.println("Input: \"" + str + "\" -> Longest substring length: " + lengthOfLongestSubstring(str));
        }
    }
}
