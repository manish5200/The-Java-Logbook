package stream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TerminalOps{
    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // 1. collect
        list.stream().skip(1).collect(Collectors.toList());
        list.stream().skip(1).toList();

        // 2. forEach
        list.stream().forEach(x -> System.out.println(x));
        list.stream().forEach(System.out::println);

        // 3. reduce : Combine elements to produce a single result
        Optional<Integer> reduced = list.stream().reduce((x, y) -> x + y);
        Optional<Integer> reduced1 = list.stream().reduce(Integer::sum); // method reference
        int sum = reduced.get();
        System.out.println(sum);

        // 4. count :-> have seen earlier

        // 5. anyMatch, allMatch, noneMatch

        boolean anyMatchRes = list.stream().anyMatch(x -> x % 2 == 0);
        System.out.println(anyMatchRes);

        boolean allMatchRes = list.stream().allMatch(x -> x > 0);
        System.out.println(allMatchRes);

        boolean noneMatchRes = list.stream().noneMatch(x -> x < 0);
        System.out.println(noneMatchRes);


        // 6. findFirst, findAny
        System.out.println(list.stream().findFirst().get());
        System.out.println(list.stream().findAny().get());

        // 7. toArray
        Object[] array = Stream.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10).toArray();

        // 8. min & min
        Optional<Integer> max = Stream.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10).max((alpha,beta)-> alpha-beta);
        System.out.println("Max: " + max.get());

        Optional<Integer> min = Stream.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10).min(Comparator.naturalOrder());
        System.out.println("Min: " + min.get());

        // 9. forEachOrdered
        List<Integer> list1 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        System.out.println("Using forEach with parallel stream: ");
        list1.parallelStream().forEach(System.out::println);

        System.out.println("Using forEachOrder with parallel  stream: ");
        list1.stream().forEachOrdered(System.out::println);


        // Example combined : Filtering and Collecting name's length > 3
        List<String>names = List.of("Alice", "Bob","Charlie", "David", "Einstein");
        System.out.println(names.stream().filter( str -> str.length() > 3).toList());

        // Example : Squaring and sorting numbers
        List<Integer> numbers = Arrays.asList(5,2,9,1,6,8,3,7);
        System.out.println(numbers.stream().map(x -> x * x).sorted().toList());

        // Example : Summing Values
        List<Integer>numbers1 = List.of(1,2,3,4,5,6,7,8,9,10);
        System.out.println(numbers1.stream().reduce(Integer::sum).get());

        // Example : Counting Occurrences of Characters
        String sentence = "Hello World";
        System.out.println(sentence.chars().filter(ch -> ch == 'l').count());


        // Example
        // Stream cannot be operated/resued after a termination ops has been called
        Stream<String>namesStream = names.stream();
        namesStream.forEach(System.out::println);
        List<String> ls = namesStream.map(String::toUpperCase).toList(); // Exception : Stream has been already consumed


        // Stateful(sorted... :- Need to know every ele) & Stateless ops (map .. :- Seeing one ele at once)

    }
}
