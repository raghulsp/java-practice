// class
public class ThreeTriangles {

    // Pattern 1 (Left triangle): right-angle at bottom-left
    // Stars increase each row — left-aligned
    // Row 1: *
    // Row 2: * *
    // Row 3: * * *
    // Row 4: * * * *
    // Row 5: * * * * *
    public static void leftTriangle(int n) {
        System.out.println("Pattern 1 — Left triangle (right-angle bottom-left):");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
                if (j < i)
                    System.out.print(" ");
            }
            System.out.println();
        }
    }

    // Pattern 2 (Middle triangle): right-angle at top-right
    // Stars decrease each row — right-aligned (leading spaces increase)
    // Row 1: * * * * *
    // Row 2: * * * *
    // Row 3: * * *
    // Row 4: * *
    // Row 5: *
    public static void middleTriangle(int n) {
        System.out.println("\nPattern 2 — Middle triangle (right-angle top-right):");
        for (int i = 1; i <= n; i++) {
            // leading spaces grow as rows go down
            for (int s = 1; s < i; s++) {
                System.out.print("  "); // 2 spaces per indent (accounts for "* ")
            }
            // stars decrease
            int stars = n - i + 1;
            for (int j = 1; j <= stars; j++) {
                System.out.print("*");
                if (j < stars)
                    System.out.print(" ");
            }
            System.out.println();
        }
    }

    // Pattern 3 (Right triangle): right-angle at bottom-right
    // Stars increase each row — right-aligned (leading spaces decrease)
    // Row 1: *
    // Row 2: * *
    // Row 3: * * *
    // Row 4: * * * *
    // Row 5: * * * * *
    public static void rightTriangle(int n) {
        System.out.println("\nPattern 3 — Right triangle (right-angle bottom-right):");
        for (int i = 1; i <= n; i++) {
            // leading spaces decrease as rows go down
            int spaces = n - i;
            for (int s = 0; s < spaces; s++) {
                System.out.print("  "); // 2 spaces per indent
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
                if (j < i)
                    System.out.print(" ");
            }
            System.out.println();
        }
    }

    // Inverted pyramid = Pattern 1 (left) + Pattern 3 (right) mirrored together
    // OR simply: wide top, narrow bottom, centered
    // Shown here as all 3 patterns printed in sequence
    public static void main(String[] args) {
        int n = 5;

        leftTriangle(n);
        middleTriangle(n);
        rightTriangle(n);

        // Bonus: combined inverted pyramid using pattern logic
        System.out.println("\n--- Combined: Inverted Pyramid ---");
        for (int i = 1; i <= n; i++) {
            // leading spaces (i-1)
            for (int s = 1; s < i; s++)
                System.out.print(" ");
            // stars = 2*(n-i)+1
            int stars = 2 * (n - i) + 1;
            for (int j = 1; j <= stars; j++) {
                System.out.print(j % 2 == 0 ? " " : "*");
            }
            System.out.println();
        }
    }
}
