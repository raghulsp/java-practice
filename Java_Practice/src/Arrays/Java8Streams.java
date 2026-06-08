import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Java8Streams {

    public static void main(String[] args) {

        List<String> names = List.of("Alice", "Bob", "Charlie", "Dave", "Eve", "Anna");
        List<Integer> numbers = List.of(5, 3, 8, 1, 9, 2, 7, 3);

        // filter + map + collect: names starting with "A", uppercased
        List<String> namesStartingWithA = names.stream()
                .filter(n -> n.startsWith("A"))
                .map(String::toUpperCase)
                .collect(Collectors.toList());
        System.out.println("filter+map+collect: " + namesStartingWithA);

        // sorted with a comparator: by length, then alphabetically
        List<String> sortedByLength = names.stream()
                .sorted(Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()))
                .collect(Collectors.toList());
        System.out.println("sorted by length then name: " + sortedByLength);

        // reduce: sum and max
        int sum = numbers.stream().reduce(0, Integer::sum);
        Optional<Integer> max = numbers.stream().reduce(Integer::max);
        System.out.println("reduce sum: " + sum + ", reduce max: " + max.orElse(null));

        // count, anyMatch, allMatch, noneMatch
        long countOver5 = numbers.stream().filter(n -> n > 5).count();
        boolean anyOver8 = numbers.stream().anyMatch(n -> n > 8);
        boolean allPositive = numbers.stream().allMatch(n -> n > 0);
        boolean noneNegative = numbers.stream().noneMatch(n -> n < 0);
        System.out.println("count>5: " + countOver5 + ", any>8: " + anyOver8
                + ", allPositive: " + allPositive + ", noneNegative: " + noneNegative);

        // distinct + sorted
        List<Integer> distinctSorted = numbers.stream().distinct().sorted().collect(Collectors.toList());
        System.out.println("distinct sorted: " + distinctSorted);

        // limit + skip
        List<Integer> page = numbers.stream().sorted().skip(2).limit(3).collect(Collectors.toList());
        System.out.println("skip(2).limit(3) of sorted: " + page);

        // map to int + summary statistics
        IntStream lengths = names.stream().mapToInt(String::length);
        System.out.println("name length stats: " + lengths.summaryStatistics());

        // collectors: joining
        String joined = names.stream().collect(Collectors.joining(", ", "[", "]"));
        System.out.println("joined: " + joined);

        // collectors: groupingBy
        Map<Integer, List<String>> byLength = names.stream()
                .collect(Collectors.groupingBy(String::length));
        System.out.println("grouped by length: " + byLength);

        // collectors: partitioningBy
        Map<Boolean, List<Integer>> evenOdd = numbers.stream()
                .collect(Collectors.partitioningBy(n -> n % 2 == 0));
        System.out.println("partitioned even/odd: " + evenOdd);

        // collectors: counting / averaging combined with groupingBy (downstream collector)
        Map<Integer, Long> countByLength = names.stream()
                .collect(Collectors.groupingBy(String::length, Collectors.counting()));
        System.out.println("count by length: " + countByLength);

        // flatMap: flatten a list of lists
        List<List<Integer>> nested = List.of(List.of(1, 2), List.of(3, 4), List.of(5));
        List<Integer> flat = nested.stream().flatMap(List::stream).collect(Collectors.toList());
        System.out.println("flatMap flattened: " + flat);

        // Stream.of + peek (debugging intermediate values) + forEach (terminal)
        Stream.of("x", "y", "z")
                .peek(s -> System.out.println("peek saw: " + s))
                .map(String::toUpperCase)
                .forEach(s -> System.out.println("forEach got: " + s));

        // IntStream.range for numeric generation
        int sumOfSquares = IntStream.range(1, 6) // 1..5
                .map(n -> n * n)
                .sum();
        System.out.println("sum of squares 1..5: " + sumOfSquares);

        // findFirst / findAny with Optional
        Optional<String> firstLongName = names.stream().filter(n -> n.length() > 4).findFirst();
        System.out.println("first name longer than 4 chars: " + firstLongName.orElse("none"));

        // toMap collector
        Map<String, Integer> nameToLength = names.stream()
                .collect(Collectors.toMap(n -> n, String::length));
        System.out.println("name -> length map: " + nameToLength);

    }

}
