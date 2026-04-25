package stream;

import java.util.*;
import java.util.stream.Collectors;

public class CollectorsDemo {
    public static void main(String[] args) {
        // Collectors is a utility class
        // provides a set of methods to create a common collectors

        // 1. Collecting to a list
        List<String> names = List.of("Alice", "Bob", "Charlie", "David");
        List<String> res = names.stream()
                .filter(name -> name.startsWith("A"))
                .collect(Collectors.toList());
        System.out.println(res);

        // 2. Collecting to a set
        List<Integer> numbers = Arrays.asList(1, 2, 1, 2, 6, 6, 7, 8, 9, 10);
        Set<Integer> sets = numbers.stream().collect(Collectors.toSet());
        System.out.println(sets);

        // 3. Collecting to a specified collection
        ArrayDeque<String> collect = names.stream().collect(Collectors.toCollection(() -> new ArrayDeque<>()));
        System.out.println(collect);

        // 4. Joining Strings
        String concatenatedNames = names.stream().map(String::toUpperCase).collect(Collectors.joining(","));
        System.out.println(concatenatedNames);

        // 5. Summarizing Data
        // Generate statistical summary (count,sum,min,avg,max)
        List<Integer> number = Arrays.asList(2,3,5,7,11);
        IntSummaryStatistics stats = number.stream().collect(Collectors.summarizingInt(x -> x));
        System.out.println(stats);
        System.out.println(
                "Count: " + stats.getCount() + "\n" +
                "Sum: " + stats.getSum() + "\n" +
                "Min: " + stats.getMin()+ "\n" +
                "Max: " + stats.getMax() + "\n" +
                "Average: " + stats.getAverage()

        );

        // 6. Calculating Average
        Double avg =  number.stream().collect(Collectors.averagingInt(x -> x));
        System.out.println("Average: " + avg);

        // 7. Counting Elements
        Long count = number.stream().collect(Collectors.counting());
        System.out.println("Count: " + count);

        // 8. Grouping Elements
        // groupingBy(on Basis Of What Want to Group)
        List<String> words = Arrays.asList("hello", "world", "java", "streams", "collecting");
        Map<Integer, List<String>> grouping1 = words.stream().collect(Collectors.groupingBy(String::length));
        System.out.println(grouping1);

        // groupingBy(on Basis Of What Want to Group, Collector.whatever)
        Map<Integer, String> grouping2 = words.stream().collect(Collectors.groupingBy(String::length, Collectors.joining(",")));
        Map<Integer, Long> grouping21= words.stream().collect(Collectors.groupingBy(String::length, Collectors.counting()));
        System.out.println(grouping2);
        System.out.println(grouping21);

        // groupingBy(on Basis Of What Want to Group, TreeMap::new and others too , Collector.whatever)
        TreeMap<Integer, Long> grouping3 = words.stream().collect(Collectors.groupingBy(String::length, TreeMap::new, Collectors.counting()));
        System.out.println(grouping3);

        // 9. Partitioning Elements
        // Partitions elements into two groups (true and false) based on a predicate
        Map<Boolean, List<String>> portioning1 = words.stream().collect(Collectors.partitioningBy(str -> str.length() > 5));
        System.out.println(portioning1);

        // Partitions elements into two groups (true and false) based on a predicate and also can use collector inside
        Map<Boolean, Long> partitioning2 = words.stream().collect(Collectors.partitioningBy(str -> str.length() > 5, Collectors.counting()));
        System.out.println(partitioning2);

        // 10. Mapping & Collecting
        // Applies a mapping function before collecting
        List<String> mappingAndCollecting = words.stream().collect(Collectors.mapping(String::toUpperCase, Collectors.toList()));
        System.out.println(mappingAndCollecting);

        // Example 1: Collecting names by length
        List<String> l1 = Arrays.asList("Anna", "Bob", "Alexander","Brian","Alice");

        Map<Integer, List<String>> res1 = l1.stream().collect(Collectors.groupingBy(String::length, Collectors.toList()));
        System.out.println(res1);

        // Example 2: Counting Word Occurrences
        String sentence = "hello world hello java world";
        Map<String, Long> res2 = Arrays.stream(sentence.split(" ")).collect(Collectors.groupingBy(x -> x, Collectors.counting()));
        System.out.println(res2);

        // Example 3: Partitioning Even and Odd Numbers
        List<Integer> l2 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        Map<Boolean, List<Integer>> res3 = l2.stream().collect(Collectors.partitioningBy(x -> x % 2 == 0));
        System.out.println(res3);

        // Example 4. Summing Values in a map
        Map<String, Integer> items = Map.of(
                "Apple" , 10,
                "Banana", 20,
                "Orange" , 30
        );
        int itemCount = items.values().stream().reduce(Integer::sum).get();
        System.out.println(itemCount);
        IntSummaryStatistics itemStats = items.values().stream().collect(Collectors.summarizingInt(x -> x));
        System.out.println(itemStats.getSum());
        Integer itemCount2 = items.values().stream().collect(Collectors.summingInt(num -> num));
        System.out.println(itemCount2);

        int itemCount3 = items.values().stream().mapToInt(x -> x).sum();
        System.out.println(itemCount3);

        // Example 5: Creating a map from Stream Elements : [string -> len(string)]
        List<String> fruits = Arrays.asList("Apple", "Banana", "Orange", "Cherry");
        Map<String, Integer> mapping = fruits.stream().collect(Collectors.toMap(String::toUpperCase, String::length));
        System.out.println(mapping);

        // Example 6: Using toMap() find the count of the words
        List<String>words2 = List.of("apple", "banana", "apple", "orange", "banana", "apple", "orange");
        Map<String, Integer> mappingMerge = words2.stream().collect(Collectors.toMap(key -> key, val -> 1, (x,y) -> (x+y)));
        System.out.println(mappingMerge);
    }
}
