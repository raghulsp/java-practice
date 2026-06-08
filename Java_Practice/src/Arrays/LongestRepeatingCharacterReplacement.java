package Arrays;

public class LongestRepeatingCharacterReplacement {

    public static void main(String[] args) {
        // Test input — string and max number of allowed character replacements
        String s = "AABABBA";
        int k = 1;

        // Expected output: 4 (e.g. replace one B to get "AABA" or "ABBB")
        System.out.println(characterReplacement(s, k));
    }

    public static int characterReplacement(String s, int k) {

        int windowStart = 0;
        int mostCharCountSeen = 0;
        int longestValidWindow = 0;
        int[] charCountInWindow = new int[26];

        for(int windowEnd = 0; windowEnd < s.length(); windowEnd++){
            char incomingChar = s.charAt(windowEnd);
            int incomingCharIndex = incomingChar - 'A';

            charCountInWindow[incomingCharIndex]++;

            int incomingCharCount = charCountInWindow[incomingCharIndex];

            if(incomingCharCount > mostCharCountSeen){
                mostCharCountSeen = incomingCharCount;
            }

            int currentWindowSize = windowEnd - windowStart + 1;

            int replacementsNeeded = currentWindowSize - mostCharCountSeen;

            if(replacementsNeeded > k){
                char outgoingChar = s.charAt(windowStart);
                int outgoingCharIndex = outgoingChar - 'A';
                charCountInWindow[outgoingCharIndex]--;
                windowStart++;
            }

            int updatedWindow = windowEnd - windowStart + 1;
            if(updatedWindow > longestValidWindow){
                longestValidWindow = updatedWindow;
            }
        }
        return longestValidWindow;
    }

}
