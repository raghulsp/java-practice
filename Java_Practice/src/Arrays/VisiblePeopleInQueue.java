package Arrays;

import java.util.ArrayDeque;
import java.util.Deque;

public class VisiblePeopleInQueue {

    public static void main(String[] args) {
        // Test input — expected output: [3, 1, 2, 1, 1, 0]
        int[] heights = { 10, 6, 8, 5, 11, 9 };

        // Compute how many people each person can see to their right
        int[] result = countVisiblePeople(heights);

        // Print the result array
        for (int count : result) {
            System.out.print(count + " ");
        }
        System.out.println();
    }

    public static int[] countVisiblePeople(int[] heights) {
        // Edge case guard — nothing to compute for a null or empty queue
        if (heights == null || heights.length == 0) {
            return new int[0];
        }

        // visibleCounts[i] will hold how many people person i can see to the right
        int[] visibleCounts = new int[heights.length];

        // Stack of heights of people standing to the RIGHT of the current person,
        // kept in decreasing order from bottom to top (tallest at the bottom)
        Deque<Integer> peopleToTheRight = new ArrayDeque<>();

        // Walk from the rightmost person toward the left, so that when we reach
        // person i, the stack already contains everyone to their right
        for (int currentIndex = heights.length - 1; currentIndex >= 0; currentIndex--) {

            // Height of the person we are currently figuring out the answer for
            int currentHeight = heights[currentIndex];

            // Count of people this person can see; starts at zero
            int numberVisible = 0;

            // Look at the people to our right, nearest first
            while (!peopleToTheRight.isEmpty()) {

                // The nearest person to our right we haven't accounted for yet
                int nearestPersonHeight = peopleToTheRight.peek();

                // We can always see the nearest person to our right, whether they
                // are shorter (we see over them) or taller (we see up to them)
                numberVisible++;

                // Decide whether this nearest person is tall enough to block our
                // view of everyone standing beyond them
                boolean nearestPersonBlocksView = nearestPersonHeight >= currentHeight;

                // If they block our view, we cannot see anyone further right —
                // stop here, and leave them on the stack (they still matter for
                // the people standing further to OUR left)
                if (nearestPersonBlocksView) {
                    break;
                }

                // They are shorter, so they don't block us — remove them and keep
                // looking past them at whoever stands further to the right
                peopleToTheRight.pop();
            }

            // Record the answer for the current person
            visibleCounts[currentIndex] = numberVisible;

            // Add the current person to the stack so they're "to the right"
            // for the people we process next (those further left)
            peopleToTheRight.push(currentHeight);
        }

        // Every person now has their visible count filled in
        return visibleCounts;
    }
}
