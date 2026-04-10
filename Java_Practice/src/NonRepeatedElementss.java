import java.util.*;

public class NonRepeatedElementss {
    public static List<Integer> findNonRepeatedElements(int[] array) {

        List<Integer> nonRepeated = new ArrayList<>();
        Map<Integer, Integer> elementCountInArray = new HashMap<>();

        for (int element : array) {
            elementCountInArray.put(element, elementCountInArray.getOrDefault(element, 0) + 1);
        }

        for (Map.Entry<Integer, Integer> entry : elementCountInArray.entrySet()) {
            if (entry.getValue() == 1) {
                nonRepeated.add(entry.getKey());
            }

        }

        return nonRepeated;

    }

    public static void main(String[] args) {
        int[] array = { 1, 2, 2, 3, 3, 4, 5, 6, 6 };
        System.out.println(findNonRepeatedElements(array));
    }
}
