public class ArrayElementSearch {
    public static void main(String[] args) {

        int[] arr = { 1, 5, 6, 7, 4, 8 };

        int target = 4;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                System.out.println("Target " + target + " is found at index " + i);
            }
        }

    }
}
