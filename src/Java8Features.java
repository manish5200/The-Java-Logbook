import java.util.Arrays;
import java.util.List;
import java.util.function.*;
import java.util.stream.Collectors;

public class Java8Features {

    public static void main(String[] args) {

        //Streams

        // Java 8 --> minimal Code, Functional Programming
        // Java 8 --> lambda expressions, Streams, Date & Time API


        //Lambda Expressions : Overview
        // lambda expression is an anonymous function (no name, no return type, no access modifier)

        MathOperation sumOperation = ( a,b) -> a + b ;
        MathOperation productOperation = (a,b) -> a * b;

        int result = sumOperation.operate(1,2);
        System.out.println(result);


        // Predicate --> Functional Interface (Boolean)
        Predicate<Integer> isEven = x -> x % 2 == 0;
        System.out.println(isEven.test(5));

        Predicate<String>isWordStartsWith = str -> str.toLowerCase().startsWith("a");
        Predicate<String>isEndsWith = str -> str.toLowerCase().endsWith("t");

        Predicate<String> combine = isWordStartsWith.and(isEndsWith);
        System.out.println(combine.test("Ankit"));

        //Function -> work for you

        Function<Integer,Integer> doubleTheValue = num -> num*2;
        Function<Integer,Integer> tripleTheValue = num -> num*3;

        System.out.println(doubleTheValue.andThen(tripleTheValue).apply(5));
        System.out.println(doubleTheValue.compose(tripleTheValue).apply(5));

        Function<Integer,Integer> identityFunction = Function.identity();
        System.out.println(identityFunction.apply(5));


        //Consumer
        Consumer<Integer> consumer = (x) -> System.out.println(x);
        consumer.accept(21);

        List<Integer> list = Arrays.asList(1,2,3,4,5);
        Consumer<List<Integer>> printList = nums -> {
            for(int num : nums){
                System.out.print(num + " | ");
            }
        };
        printList.accept(list);


        //Supplier
        Supplier<String> supplier = () -> "Hello world";
        System.out.println(supplier.get());


        //Combined Example
        Predicate<Integer>predicate = x -> x % 2 == 0;
        Function<Integer,Integer>function = x -> x * 2;
        Consumer<Integer>consumer1 =  x -> System.out.println(x);
        Supplier<Integer>supplier1 = () -> 100;

        if(predicate.test(supplier1.get())){
            consumer1.accept(function.apply(supplier1.get()));
        }

        //BiPredicate , BiFunction, BiFunction
        BiPredicate<Integer,Integer>isSumEven = (x,y) -> (x+y)%2==0;
        System.out.println(isSumEven.test(2,2));

        BiConsumer<Integer,String> printSomething = (x ,y) ->{
           System.out.print(x + " | ");
            System.out.println(y);
        };
        printSomething.accept(10,"Manish");
        BiFunction<String,String,Integer> biFunction = (x, y) -> (x + y).length();
        System.out.println(biFunction.apply("Manish", "Singh"));

        Function<Integer,Integer> function1 = x -> x * 2;
        UnaryOperator<Integer> unaryOperator = x -> x * 2;


        //Method Reference --> use method without invoking & in place of lambda expression
        List<String>students = List.of("Raam", "Shyam","Ghanshyam");
        students.forEach(x -> System.out.println(x));
        students.forEach(System.out::println); // :: -> method reference


        //Constructor Reference
        List<String>names = Arrays.asList("A","B","C");

        names.stream()
                .map( x -> new MobilePhone(x))
                .collect(Collectors.toList());

        names.stream()
                .map(MobilePhone::new)
                .collect(Collectors.toList());


    }
}
class MobilePhone{
    String name;

    public MobilePhone(String name) {
        this.name = name;
    }
}

interface MathOperation{
    int operate(int a, int b);
}


