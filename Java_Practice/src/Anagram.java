import java.util.Arrays;

public class Anagram {

    // Method 1: Using sorting
    public static boolean areAnagrams(String str1, String str2) {
        // Remove spaces and convert to lowercase
        String s1 = str1.replaceAll("\\s", "").toLowerCase();
        String s2 = str2.replaceAll("\\s", "").toLowerCase();

        // If lengths are different, they can't be anagrams
        if (s1.length() != s2.length()) {
            return false;
        }

        // Convert to char arrays and sort
        char[] arr1 = s1.toCharArray();
        char[] arr2 = s2.toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        // Compare sorted arrays
        return Arrays.equals(arr1, arr2);
    }

    // Method 2: Using character frequency (HashMap approach)
    public static boolean areAnagramsFrequency(String str1, String str2) {
        String s1 = str1.replaceAll("\\s", "").toLowerCase();
        String s2 = str2.replaceAll("\\s", "").toLowerCase();

        if (s1.length() != s2.length()) {
            return false;
        }

        // Count character frequencies
        int[] charCount = new int[26];

        for (char c : s1.toCharArray()) {
            charCount[c - 'a']++;
        }

        for (char c : s2.toCharArray()) {
            charCount[c - 'a']--;
        }

        // Check if all counts are zero
        for (int count : charCount) {
            if (count != 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        // Test cases
        String str1 = "listen";
        String str2 = "silent";

        // System.out.println("Method 1 (Sorting):");
        // System.out.println(str1 + " and " + str2 + " are anagrams: " +
        // areAnagrams(str1, str2));
        // System.out.println();

        System.out.println("Method 2 (Frequency Count):");
        System.out.println(str1 + " and " + str2 + " are anagrams: " + areAnagramsFrequency(str1, str2));
        System.out.println();

        // More test cases
        System.out.println("Testing other cases:");
        System.out.println("'hello' and 'world': " + areAnagrams("hello", "world"));
        System.out.println("'The Eyes' and 'They See': " + areAnagrams("The Eyes", "They See"));
        System.out.println("'abc' and 'def': " + areAnagrams("abc", "def"));
    }
}
