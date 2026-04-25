package stream;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;

public class ParallelStream {
    public static void main(String[] args) {
        // A type of stream that enables parallel processing of elements
        // Allowing multiple thread to process parts of the stream simultaneously
        // This can significantly improve performance for large data set
        long start = System.currentTimeMillis();
        List<Integer> list = Stream.iterate(1, x -> x + 1).limit(20000).toList();

        List<Long> listOfFactorials = list.stream()
                .map(ParallelStream::factorial)
                .toList();
        long end = System.currentTimeMillis();
        System.out.println("Time taken with sequential stream: " + (end - start) + " ms");


        start = System.currentTimeMillis();
        listOfFactorials = list.parallelStream()
                .map(ParallelStream::factorial)
                .toList();
        end = System.currentTimeMillis();
        System.out.println("Time taken with parallel stream: " + (end - start) + " ms");

        // Parallel streams are most effective for CPU-intensive or large datasets where tasks are independent
        // They may add overhead for simple tasks or small datasets

        //Cumulative Sum
        // [1,2,3,4,5]  --> [1,3,6,10,15] // depending on others
        List<Integer> integers = List.of(1,2,3,4,5);
        AtomicInteger sum = new AtomicInteger(0);
        List<Integer> cumulativeSum = integers.parallelStream()
                .map(sum::addAndGet).toList();

        System.out.println("Expected Cumulative Sum: [1,3,6,10,15]");
        System.out.println("Actual result with parallel stream: " + cumulativeSum);

    }

    private static long factorial(int x) {
        long result = 1;
        for (int i = 2; i <= x; i++) {
            result *= i;
        }
        return result;
    }
}
