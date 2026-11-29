package com.florebenciafilsaime.labs;

import com.florebenciafilsaime.misc.Item;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.OptionalDouble;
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
        Stream<List<String>> streamList = Stream.of(Arrays.asList("a", "b"), Arrays.asList("a", "c"));

    }
}
