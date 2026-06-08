public class ArrayMissingNumber {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8 , 10};

        int n = arr.length;

        int naturalSum = (n + 1) * (n + 2) / 2;

        int arraySum = 0;

        for (int num : arr) {
            arraySum += num;
        }

        System.out.println("Missing number is: " + (naturalSum - arraySum));

    }
}
