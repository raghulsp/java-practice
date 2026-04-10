public class PalindromeString {
    /*
     * Problem: Check if a string is a palindrome
     * A palindrome reads the same forwards and backwards
     * Ignore spaces, punctuation, and case
     * Example: "Race car" -> true
     * Example: "hello" -> false
     */

    public static boolean isPalindrome(String str) {
        String cleaned = str.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        int left = 0;
        int right = cleaned.length() - 1;

        while (left < right) {
            if (cleaned.charAt(left) != cleaned.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }

    public static void main(String[] args) {
        String[] testCases = {
                "race car",
                "A man, a plan, a canal: Panama",
                "hello",
                "12321",
                "was it a car or a cat i saw?",
                "12345",
                "Madam",
                "a"
        };

        for (String str : testCases) {
            System.out.println("\"" + str + "\" is palindrome: " + isPalindrome(str));
        }
    }
}
