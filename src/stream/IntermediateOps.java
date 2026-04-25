package stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class IntermediateOps {
    public static void main(String[] args) {
        // Intermediate ops transforms a stream into another stream
        // They are lazy, meaning they don't execute until a terminal operation is invoked

        // 1. Filter
        List<String> stringList = Arrays.asList("Akshit", "Raam", "Shyam","Akshit", "Ghanshyam");
        Stream<String> filteredStream = stringList.stream()
                .filter(str -> str.startsWith("A"));
        // no filtering at this point
        long res = filteredStream.count();
        System.out.println(res);

        // 2. map()
        Stream<String> stringStream = stringList.stream()
                .map(String::toUpperCase);

        // 3. sorted
        Stream<String> sortedStream = stringList.stream()
                .sorted();
        Stream<String> sortedStreamUsingCustomComparator = stringList.stream()
                .sorted((a,b) -> a.length() - b.length());


        // 4. distinct
        System.out.println(stringList.stream()
                .filter(str -> str.startsWith("A")).distinct().count());

        // 5. limit
        System.out.println( Stream.iterate(1, x -> x +1).limit(100).count());

        // 6. skip
       Stream.iterate(1, i -> i + 1).skip(10).limit(100).forEach(System.out::println);

       // 7. peak()
       // Perform an action on each element as it is consumed
        Stream.iterate(1, x -> x +1).skip(10).limit(100).peek(System.out::println).count();

        // 8. flatMap
        // Handle streams of collections , lists, or arrays where each element is itself a collection
        // Flatten nested structures (e.g., lists within lists) so that they can be processed as a single sequence of elements
        // Transform and flatten elements at the same time
        List<List<String>> listOfLists = Arrays.asList(
                List.of("apple","banana"),
                List.of("orange","kiwi"),
                List.of("pears","grape")
        );
        System.out.println(listOfLists.get(1).get(1));

        List<String> fruits = listOfLists.stream().flatMap(x -> x.stream().map(str -> str.toUpperCase())).toList();
        System.out.println(fruits);

        List<String> sentences = Arrays.asList(
                "Hello world",
                "Java streams are powerful",
                "flatMap is useful"
        );

        System.out.println(sentences
                .stream()
                .flatMap(sentence -> Arrays.stream(sentence.split(" "))
                        .map(String::toUpperCase))
                        .toList());

    }
}
