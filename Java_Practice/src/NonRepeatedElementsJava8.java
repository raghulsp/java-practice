import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class NonRepeatedElementsJava8 {

    public static void main(String[] args) {
        int[] array = { 1, 1, 2, 2, 3, 4, 5, 5, 6, 6, 7, 8, 8 };
        System.out.println(findNonRepeatedElements(array));
    }

    public static List<Integer> findNonRepeatedElements(int[] array) {
        return Arrays.stream(array)
                .boxed()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue() == 1)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

}
