import java.util.Arrays;

public class AnagramCheck {
    /*
     * Problem: Check if two strings are anagrams
     * An anagram is when both strings contain exact same characters with same
     * frequency
     * Example: "listen" and "silent" are anagrams
     * Example: "hello" and "hallo" are not anagrams
     */

    public static boolean areAnagrams(String str1, String str2) {
        if (str1.length() != str2.length()) {
            return false;
        }

        char[] arr1 = str1.toLowerCase().toCharArray();
        char[] arr2 = str2.toLowerCase().toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        return Arrays.equals(arr1, arr2);
    }

    public static void main(String[] args) {
        String[][] testCases = {
                { "listen", "silent" },
                { "hello", "hallo" },
                { "python", "typhon" },
                { "abc", "def" },
                { "", "" },
                { "a", "a" }
        };

        for (String[] pair : testCases) {
            boolean result = areAnagrams(pair[0], pair[1]);
            System.out.println("\"" + pair[0] + "\" and \"" + pair[1] + "\" are anagrams: " + result);
        }
    }
}
