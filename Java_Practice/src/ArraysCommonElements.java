import java.util.HashSet;

public class ArraysCommonElements {

    public static void main(String[] args) {
        int[] array1 = { 1, 2, 3, 4, 5, 6, 7, 8 };
        int[] array2 = { 8, 9, 10, 11, 12, 4, 22 };

        HashSet<Integer> set = new HashSet<>();
        for (int num : array1) {
            set.add(num);
        }

        System.out.print("Common elements: ");
        for (int num : array2) {
            if (set.contains(num)) {
                System.out.print(num + " ");
            }
        }
    }

}
