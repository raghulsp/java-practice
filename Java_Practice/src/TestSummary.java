import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class TestSummary {
    public static Map<Status, Long> getExecutionSummary(List<TestResult> results) {
        if (results == null || results.isEmpty()) {
            return Collections.emptyMap();
        }

        return results.stream()
                .collect(Collectors.groupingBy(
                        TestResult::getStatus, Collectors.counting()));
    }

    public static void main(String[] args) {
        List<TestResult> results = Arrays.asList(
                new TestResult("Test1", Status.PASS),
                new TestResult("Test2", Status.FAIL),
                new TestResult("Test3", Status.PASS));

        System.out.println(getExecutionSummary(results));

    }

}
