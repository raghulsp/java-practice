public class LongstSubstrng {

    public static int findLongestLength(String s) {
        java.util.Set<Character> seen = new java.util.HashSet<>();
        int left = 0;
        int longest = 0;

        for (int right = 0; right < s.length(); right++) {
            char current = s.charAt(right);
            boolean isDuplicate = seen.contains(current);

            while (isDuplicate) {
                char leftChar = s.charAt(left);
                seen.remove(leftChar);
                left++;
                isDuplicate = seen.contains(current);
            }

            seen.add(current);

            int windowLength = right - left + 1;
            boolean isNewLongest = windowLength > longest;
            if (isNewLongest) {
                longest = windowLength;
            }
        }

        return longest;
    }

    public static void main(String[] args) {
        System.out.println(findLongestLength("abcabcbb")); // 3
    }
}