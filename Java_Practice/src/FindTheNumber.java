import java.util.ArrayList;
import java.util.List;

public class FindTheNumber {

    public static void main(String[] args) {
        List<Integer> nums = new ArrayList<>();
        nums.add(1);
        nums.add(2);
        nums.add(3);
        System.out.println(findNumber(nums, 3));
    }

    public static String findNumber(List<Integer> arr, int k) {
        // Write your code here

        for (int num : arr) {
            if (num == k) {
                return "YES";
            }
        }

        return "NO";

    }

}
