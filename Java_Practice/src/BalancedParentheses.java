import java.util.Stack;

public class BalancedParentheses {
    /*
     * Problem: Check if parentheses/brackets are balanced
     * Valid pairs: (), {}, []
     * Example: "{[()]}" -> true
     * Example: "{[(])}" -> false
     */

    public static boolean isBalanced(String str) {
        Stack<Character> stack = new Stack<>();

        for (char ch : str.toCharArray()) {
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            } else if (ch == ')' || ch == '}' || ch == ']') {
                if (stack.isEmpty()) {
                    return false;
                }

                char top = stack.pop();

                if ((ch == ')' && top != '(') ||
                        (ch == '}' && top != '{') ||
                        (ch == ']' && top != '[')) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }

    public static void main(String[] args) {
        String[] testCases = {
                "{[()]}",
                "{[(])}",
                "((()))",
                "({[}])",
                "",
                "{",
                "()[]{}",
                "([)]"
        };

        for (String str : testCases) {
            System.out.println("\"" + str + "\" is balanced: " + isBalanced(str));
        }
    }
}
