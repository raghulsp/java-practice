public class InvertedPyramid {

    public static void printInvertedPyramid(int n) {
        for (int i = 1; i <= n; i++) {
            int cols = (i - 1) + (2 * (n - i) + 1); // leading spaces + stars with gaps
            for (int j = 1; j <= cols; j++) {
                if (j < i) {
                    System.out.print(" "); // leading space
                } else if ((j - i) % 2 == 0) {
                    System.out.print("*");
                } else {
                    System.out.print(" "); // space between stars
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int n = 5;
        System.out.println("Inverted Pyramid (n = " + n + "):");
        printInvertedPyramid(n);
    }
}