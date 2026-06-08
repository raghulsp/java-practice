package Arrays;

import java.util.Stack;

public class ValidParanthesis {

    public static void main(String[] args) {
        // Test input — mix of brackets that should close in the correct order
        String input = "({[]})";

        // Call the method and print whether the string is valid
        System.out.println(isValid(input));
    }

    public static boolean isValid(String input) {

        // Stack will hold the opening brackets we've seen but haven't closed yet
        // We use a stack because brackets must close in LIFO order:
        // the most recently opened bracket must be the first one closed
        Stack<Character> openingBracketsStack = new Stack<>();

        // Walk through every character in the string one at a time
        for (int i = 0; i < input.length(); i++) {

            // Read the current character into a named variable for readability
            char currentCharacter = input.charAt(i);

            // Decide whether this character is an opening or closing bracket
            // Opening brackets get pushed onto the stack to wait for their match
            boolean isOpeningBracket = currentCharacter == '('
                    || currentCharacter == '{'
                    || currentCharacter == '[';

            if (isOpeningBracket) {
                // Push the opening bracket so we can match it against a future closer
                openingBracketsStack.push(currentCharacter);
            } else {
                // Current character is a closing bracket
                // If the stack is empty, there's nothing to match against — invalid
                // Example: ")(" — the first ')' has no opener before it
                boolean hasNoOpenerToMatch = openingBracketsStack.isEmpty();
                if (hasNoOpenerToMatch) {
                    return false;
                }

                // Pop the most recent opening bracket — it must match this closer
                char mostRecentOpener = openingBracketsStack.pop();

                // Figure out which closer is expected for the bracket we just popped
                // This lets us state the match condition in plain terms below
                char expectedCloser;
                if (mostRecentOpener == '(') {
                    expectedCloser = ')';
                } else if (mostRecentOpener == '{') {
                    expectedCloser = '}';
                } else {
                    // The only remaining possibility is '[' since we only pushed openers
                    expectedCloser = ']';
                }

                // If the current closer doesn't match the expected one, the string is invalid
                // Example: "(]" — opener '(' expects ')', but we got ']'
                boolean closerDoesNotMatchOpener = currentCharacter != expectedCloser;
                if (closerDoesNotMatchOpener) {
                    return false;
                }
            }
        }

        // After processing every character, the stack should be empty
        // If anything is left, it means some opening bracket was never closed
        // Example: "(((" — three openers, no closers, stack still has items
        boolean allBracketsWereClosed = openingBracketsStack.isEmpty();
        return allBracketsWereClosed;
    }

}
