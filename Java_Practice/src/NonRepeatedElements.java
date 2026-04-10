import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class NonRepeatedElements {

    public static void main(String[] args) {
        int[] array = { 1, 1, 2, 2, 3, 4, 5, 5, 6, 6, 7, 8, 8 };
        System.out.println(findNonRepeatedElements(array));

    }

    public static List<Integer> findNonRepeatedElements(int[] array) {

        Map<Integer, Integer> count = new HashMap<>();

        List<Integer> nonRepeatedNums = new ArrayList<>();

        for (int num : array) {
            count.put(num, count.getOrDefault(num, 0) + 1);
        }

        for (Map.Entry<Integer, Integer> e : count.entrySet()) {
            if (e.getValue() == 1) {
                nonRepeatedNums.add(e.getKey());
            }
        }

        return nonRepeatedNums;

    }

}