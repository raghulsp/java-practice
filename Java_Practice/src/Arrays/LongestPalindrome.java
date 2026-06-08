public class LongestPalindrome {

    public static void main(String[] args) {
        // Test input — "babad" contains palindromes of length 3
        String input = "babad";

        // Call Manacher's algorithm to find the longest palindrome length
        int length = longestPalindromeLength(input);

        // Print the result — expected: 3
        System.out.println(length);
    }

    public static int longestPalindromeLength(String input) {
        // Edge case guard — null or empty string has no palindrome
        if (input == null || input.length() == 0) {
            return 0;
        }

        // Transform the string by inserting '#' between every character (and at the ends)
        // This trick converts EVEN-length palindromes into odd-length ones,
        // so we only need to handle one case during expansion.
        // Example: "abba" becomes "^#a#b#b#a#$"
        // The '^' and '$' are sentinels that prevent the expansion loop from running off the ends
        StringBuilder transformed = new StringBuilder();
        transformed.append('^');
        for (int i = 0; i < input.length(); i++) {
            transformed.append('#');
            transformed.append(input.charAt(i));
        }
        transformed.append('#');
        transformed.append('$');

        // Convert to a char array for fast index access
        char[] chars = transformed.toString().toCharArray();
        int n = chars.length;

        // radius[i] holds the radius of the longest palindrome CENTERED at index i in the transformed string
        // Radius here means: how far we can expand on each side while still matching
        int[] radius = new int[n];

        // center: index of the palindrome whose RIGHT edge currently reaches furthest to the right
        // rightBoundary: the right edge of that palindrome (exclusive boundary used for comparisons)
        // These two together form the "mirror window" that lets us reuse previously computed radii
        int center = 0;
        int rightBoundary = 0;

        // Walk through every position in the transformed string (skip sentinels at 0 and n-1)
        for (int i = 1; i < n - 1; i++) {

            // The mirror of i with respect to `center` — its reflection across the center
            // If center=10 and i=13, then mirror=7 (equidistant from center on the other side)
            int mirror = 2 * center - i;

            // KEY INSIGHT: if i is still inside the current right boundary,
            // we can reuse the radius computed at its mirror as a starting point.
            // The mirror's palindrome is reflected inside our current palindrome,
            // so i's palindrome is AT LEAST as wide as the mirror's — capped by the boundary.
            boolean iIsInsideBoundary = i < rightBoundary;
            if (iIsInsideBoundary) {
                // Take the smaller of the mirror's radius and the distance to the right boundary
                // We can't trust the mirror's radius beyond the boundary, since we haven't verified that area yet
                int distanceToBoundary = rightBoundary - i;
                radius[i] = Math.min(distanceToBoundary, radius[mirror]);
            } else {
                // i is outside the known region — no prior info, start fresh
                radius[i] = 0;
            }

            // Now try to expand the palindrome at i beyond what the mirror trick gave us
            // The sentinels '^' and '$' guarantee this loop terminates without index checks
            while (chars[i + radius[i] + 1] == chars[i - radius[i] - 1]) {
                radius[i]++;
            }

            // If the palindrome at i now extends past the current right boundary,
            // update center and rightBoundary so future iterations can use this larger window
            boolean expandedPastBoundary = i + radius[i] > rightBoundary;
            if (expandedPastBoundary) {
                center = i;
                rightBoundary = i + radius[i];
            }
        }

        // Find the maximum radius — this directly equals the length of the longest palindrome
        // in the ORIGINAL string, because of how the '#' insertion works out
        int longestLength = 0;
        for (int i = 1; i < n - 1; i++) {
            if (radius[i] > longestLength) {
                longestLength = radius[i];
            }
        }

        return longestLength;
    }
}
