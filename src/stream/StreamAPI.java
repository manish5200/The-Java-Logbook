package stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamAPI {

    public static void main(String[] args) {
        // Feature introduces in java 8
        // process collections of  data in a functional and declarative manner
        // simplify Data Processing
        // Embrace Functional Programming
        // Improve Readability and  Maintainability
        // Enable Easy Parallelism without dealing with complexity of multithreading

        // What is Stream ?
        // Stream -> A sequence/flow of elements supporting functional and descriptive programming


        // How to Use Stream ?
        // Source -> Intermediate operations -> Terminal operations
        /*
        List<Integer>names = List.of("A","B");
        1. Source: names.stream()
        2. Intermediate: filter() and map()
        3. Terminal: collect()
        */

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        System.out.println(
                numbers.stream()
                .filter(i -> i % 2 == 0)
                .count()
        );

        // Creating Stream
        // 1. From Collections
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5);
        Stream<Integer> stream = list.stream();

        // 2. From Arrays
        String[] array = {"a", "b", "c", "d", "e"};
        Stream<String> stream1 = Arrays.stream(array);

        // 3. Stream.of()
        Stream<String> stream2 = Stream.of("a", "b", "c", "d", "e");

        // 4. Infinite streams
        Stream<Integer>generate = Stream.generate(() -> 1);
        Stream.iterate(0, x -> x +1);

    }
}
