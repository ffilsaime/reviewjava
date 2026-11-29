package com.florebenciafilsaime.labs;

import com.florebenciafilsaime.misc.Item;
import com.florebenciafilsaime.misc.Person;

import java.util.*;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StreamsLab {

    public static void main(String[] args) {
        //Stream a list of int primitives between the range of 0 (inclusive) and 5 (exclusive). Calculate and
        //output the average.
        OptionalDouble average = IntStream.of(0,1,2,3,4).average();
        if (average.isPresent()) {
            System.out.println("Here is the average of a stream of ints from 0 to 4: " + average.getAsDouble());
        }

        //Stream the list and sort it so that it outputs “BoltNailScrew” i.e. alphabetic name order. Use Stream’s
        //forEach method to output the names (use the method reference version for the required Consumer
        //lambda)
        List<Item> items = List.of(new Item(1, "Screw"), new Item(2, "Nail"),
                new Item(3, "Bolt"));
        items.stream()
                .sorted(Comparator.comparing(Item::getName))
                .forEach(item -> System.out.print(item.getName()));

        /*
        * Generate a Stream<List<String>> using the Stream.of(Arrays.asList(“a”, “b”),
        * Arrays.asList(“a”, “c”))method call. Filter the stream so that only list’s
        * that contain “c” make it through the filter. Flatten the Stream<List<String>>
        * to a Stream<String> using the flatMap() operation. Note that flapMap() states
        * in the API “Each mapped stream is closed after its contents have been placed into
        * this [new] stream”. Use forEach() to output the new stream.
        * */
        System.out.println("Printing out a flattened stream of a list of strings...");
        Stream<List<String>> streamList = Stream.of(Arrays.asList("a", "b"), Arrays.asList("a", "c"));
        streamList.filter(list -> list.contains("c"))
                .flatMap(List<String>::stream)
                .forEach(System.out::println);
        System.out.println("End of flattening test...");

        /* Create a List of Integers. Stream the list and calculate the sum, using the
        sum() method from IntStream. Stream the list again and calculate the maximum
        value, using the max() method from
        IntStream
        * */
        List<Integer> randInt = List.of(28, 25, 20, 61, 7);
        int totalSum = randInt.stream()
                .flatMapToInt(IntStream::of)
                .sum();
        System.out.printf("The sum of 28, 25, 20, 61, 7: %d \n", totalSum);
        OptionalInt maxVal = randInt.stream()
                .flatMapToInt(IntStream::of)
                .max();
        if(maxVal.isPresent()) System.out.printf("The max of 28, 25, 20, 61, 7: %d\n", maxVal.getAsInt());

        /*
        * Given the Person class (in the zip file), declare a List typed for Person with the following Person’s:
            i. “Alan”, “Burke”, 22
            ii. “Zoe”, “Peters”, 20
            iii. “Peter”, “Castle”, 29
        * Using the max(Comparator) from Stream, calculate the oldest person in the list.
        * */
        List<Person> people = List.of(new Person(22, "Alan", "Burke"),
                new Person(20, "Zoe", "Peters"),
                new Person(29, "Peter", "Castle"));
        Optional<Person> oldest = people.stream().max(Comparator.comparing(Person::getAge));
        if(oldest.isPresent()) System.out.printf("The oldest person is %s at %d", oldest.get().getFirstName(),
                oldest.get().getAge());

        /*
        * Using 10, 47, 33 and 23 create a List of Integers. Stream the list and using the following
        * versions of reduce(), calculate the maximum value:
            i. Optional<T> reduce(BinaryOperator<T> accumulator)
            ii. T reduce(T identity, BinaryOperator<T> accumulator)
        * */
        List<Integer> numList = List.of(10, 47, 33, 23);
        Optional<Integer> foundMax = numList.stream()
                .reduce((num, num2) -> {
                    if (num > num2){
                        return num;
                    } else {
                        return num2;
                    }
                });
        //todo need to figure out why there's an error in the next line
//        Optional<Integer> foundMax2 = numList.stream()
//                .reduce(numList.get(0), Math::max);


    }

    /**
     * Code a method public static Optional<String> getGrade(int marks)
     * the method must:
     * i. declare an empty optional, typed for String called grade
     * ii. insert the following code:
     * if (marks > 50) {grade = Optional.of(“PASS”);} else {grade.of(“FAIL”);}
     * */
    public static Optional<String> getGrade(int marks){
        Optional<String> grade = Optional.empty();
        if (marks > 50){
            grade = Optional.of("PASS");
        } else {
            grade = Optional.of("FAIL");
        }
        return grade;
    }
}
