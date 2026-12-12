package com.florebenciafilsaime.labs;

import com.florebenciafilsaime.misc.AnotherBook;
import com.florebenciafilsaime.misc.Book;
import com.florebenciafilsaime.misc.Item;
import com.florebenciafilsaime.misc.Person;

import java.util.*;
import java.util.stream.*;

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
        if(oldest.isPresent()) System.out.printf("The oldest person is %s at %d\n", oldest.get().getFirstName(),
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

        /*
        * i. declare an Optional, typed for String named grade1 which is initialized to the return
        * value of calling getGrade(50)
        * ii. declare an Optional, typed for String named grade2 which is initialized to the return
        * value of calling getGrade(55)
        * iii. using orElse() on grade1, output the value of grade1 or “UNKNOWN”
        * iv. if(grade2.isPresent()) is true: use ifPresent(Consumer) to output the contents of
        * grade2; if false, use orElse() to output the contents of grade2 or “Empty”
        * */
        Optional<String> grade1 = getGrade(50);
        Optional<String> grade2 = getGrade(55);
        System.out.println("The first grade is a " + grade1.orElse("UNKNOWN"));
        if (grade2.isPresent()){
            grade2.ifPresent(System.out::println);
        } else {
            grade2.orElse("Empty");
        }

        /*
        * Given the Book class (in the zip file), declare a List typed for Book with the following Book’s:
        * a. title=”Thinking in Java”, price=30.0
        * b. title=”Java in 24 hrs”, price=20.0
        * c. title=”Java Recipes”, price=10.0
        * Stream the books and calculate the average price of the books whose price is > 10.
        * Change the filter to books whose price is > 90. Ensure you do not get an exception.
        * */
        List<Book> books = List.of(new Book("Thinking in Java", 30.0),
                new Book("Java in 24 hrs", 20.0), new Book("Java Recipes", 10.0));
        OptionalDouble average1 = books.stream().filter(book -> book.getPrice() > 10.0)
                .flatMapToDouble(book -> DoubleStream.of(book.getPrice()))
                .average();
        average1.ifPresent(val -> System.out.printf("This is the average of books greater than $10: %f\n", val));
        //books.forEach(book -> System.out.println("This book is available: " + book.getTitle()));
        OptionalDouble average2 = books.stream().filter(book -> book.getPrice() > 90.0)
                .flatMapToDouble(book -> DoubleStream.of(book.getPrice()))
                .average();
        average2.ifPresent(val -> System.out.printf("This is the average of books less than $90: %f\n", val));

        /*
        * Given the Book class (in the zip file), declare a List typed for Book with the following Book’s:
            a. title=”Atlas Shrugged”, price=10.0
            b. title=”Freedom at Midnight”, price=5.0
            c. title=”Gone with the wind”, price=5.0
        * Stream the books and instantiate a Map named ‘bookMap’ that maps the book title to its price. To do
        this use the collect(Collectors.toMap(Function fnToGetKey, Function fnToGetValue)). Iterate
        through ‘bookMap’ (using the Map forEach(BiConsumer) method). The BiConsumer only outputs
        prices where the title begins with “A”.
        * */
        List<Book> bookList = List.of(new Book("Atlas Shrugged", 10.0),
                new Book("Freedom at Midnight", 5.0), new Book("Gone with the wind", 5.0));
        Map<String, Double> bookMap = bookList.stream().collect(Collectors.toMap(
                Book::getTitle, Book::getPrice));
        bookMap.forEach((key, value) -> {
            if (key.startsWith("A")){
                System.out.printf("This book starts with the letter A with a price of: %f\n", value);
            }
        });

        /*
        * Given the Book class (in the zip file), declare a List typed for Book with the following Book’s:
            a. title=”Gone with the wind”, price=5.0
            b. title=”Gone with the wind”, price=10.0
            c. title=”Atlas shrugged”, price=15.0
        * In a pipeline which has no return type:
            - stream the books
            - using the collect() method, generate a Map that maps the book title to its price
            - using forEach(), output the title and price of each entry in the map
        What happened and why? Fix this by using the Collectors.toMap(Function, Function,
        BinaryOperator) method.
        * */
        List<Book> bookList2 = List.of(new Book("Gone with the wind", 5.0),
                new Book("Atlas", 15.0), new Book("Gone with the wind", 10.0));
        // this caused an IllegalStateException of Duplicate key Gone with the wind
//        Map<String, Double> bookMap2 = bookList2.stream().collect(Collectors.toMap(
//                Book::getTitle, Book::getPrice));
        Map<String, Double> bookMap2 = bookList2.stream().collect(Collectors.toMap(
                Book::getTitle, Book::getPrice, (a, b) -> a + b
        ));
        bookMap2.forEach((key, value) -> System.out.printf("%s costs %f\n", key, value));

        /*
        * Given the Person class (in the zip file), declare a List typed for Person with the following Person’s:
            a. name=”Bob”, age=31
            b. name=”Paul”, age=32
            c. name=”John”, age=33
        * Pipeline the following where the return type is double:
            - stream the people
            - filter the stream for Person’s whose age is < 30
            - map to int primitives
            - calculate the average age.
        This should generate a NoSuchElementException. Using orElse(), fix the pipeline (not the filter) so
        that 0.0 is returned instead of an exception being generated.
        * */
        //todo look if there's a way in the stream pipeline to return 0.0
        List<Person> people2 = List.of(new Person(31, "Bob", ""),
                new Person(32, "Paul", ""), new Person(33, "John", ""));
        OptionalDouble averageAge = people2.stream().filter(person -> person.getAge() < 30)
                .mapToInt(Person::getAge).average();
        //System.out.printf("The average ages of this 30 something group is %f", averageAge.getAsDouble());
        System.out.printf("The average ages of this 30 something group is %f", averageAge.orElse(0.0));

        /*
        * Declare an Optional, typed for Double, named ‘price’ using the Optional.ofNullable(20.0).
        * Output the Optional value for ‘price’ 3 times: using ifPresent(Consumer), orElse(T) and
        * orElseGet(Supplier).
            b. declare a new Optional, typed for Double, named ‘price2’ (or comment out (a) and re-use
            ‘price’). Use Optional.ofNullable again but this time, pass in null.
        i. Output ‘price2’ in a normal System.out.println().
        ii. check to see if price2 isEmpty() and if so output “empty”.
        iii. do (ii) again except this time use the more functional “ifPresent(Consumer)” method.
        iv. initialize a Double x to the return of “price2.orElse(44.0)”. Output and observe the
            value of x.
        c. declare a new Optional, typed for Double, named ‘price3’ (or comment out (b) and re-use
            ‘price’). Use Optional.ofNullable passing in null.
        i. initialize a Double z to the return of “price3.orElseThrow(() -> new
            RuntimeException(“Bad Code”). Output and observe the value of z.
        * */
        Optional<Double> price = Optional.ofNullable(20.0);
        price.ifPresent(num -> System.out.printf("Displaying %f with ifPresent()\n", num));
        System.out.printf("Displaying %f with orElse()\n", price.orElse(-37.4));
        System.out.printf("Displaying %f with orElseGet()\n", price.orElseGet(() -> 65.9));
        Optional<Double> price2 = Optional.ofNullable(null);
        //System.out.printf("Displaying price2 as %f\n", price2.get());
        if (!price2.isPresent()) System.out.println("empty");
        price2.ifPresent(num -> System.out.printf("Displaying price2 %f with ifPresent()\n", num));
        System.out.printf("Displaying price2 as %f with orElse()\n", price2.orElse(44.0));
        Optional<Double> price3 = Optional.ofNullable(null);
//        Double z = price3.orElseThrow(() -> new RuntimeException("Bad Code"));
//        System.out.printf("Displaying the value of price3: %f", z);

        /*
        * Given the AnotherBook class (in the zip file), declare a List typed for AnotherBook namely ‘books’
          with the following AnotherBook’s:
            a. title=”Gone with the wind”, genre=”Fiction” (QID 2.1858)
            b. title=”Bourne Ultimatum”, genre=”Thriller”
            c. title=”The Client”, genre=”Thriller”
        Declare the following: List<String> genreList = new ArrayList<>();
        Stream books so that genreList refers to a List containing the genres of the books in the books List.
        * */
        List<AnotherBook> anotherBooks = List.of(new AnotherBook("Gone with the wind", "Fiction"),
                new AnotherBook("Bourne Ultimatum", "Thriller"), new AnotherBook("The Client", "Thriller"));
        List<String> genreList = new ArrayList<>();
        genreList = anotherBooks.stream().flatMap(anotherBook -> Stream.of(anotherBook.getGenre()))
                .collect(Collectors.toUnmodifiableList());

        /*
        * Generate a DoubleStream using the of() method consisting of the numbers 0, 2 and 4. Note
          that this stream is a stream of primitives and not a stream of types. Filter in odd numbers only
          and sum the remaining stream. You should get 0.
          b. Using 1.0 and 3.0, generate a stream of Double’s. Map them to primitive double’s. Filter in
          even numbers only and calculate the average. Output the result without running the risk of
          generating an exception.
        * */
        DoubleStream doubles = DoubleStream.of(0, 2, 4);
        double sum = doubles.filter(num -> num % 2 == 1).sum();
        System.out.printf("Filtering out a stream of even numbers with odd and their sum is %f", sum);
        Stream<Double> doubles2 = Stream.of(1.0, 3.0);
        OptionalDouble avg = doubles2.flatMapToDouble(DoubleStream::of)
                .filter(num -> num % 2 == 0)
                .average();
        System.out.printf("Filtering out a stream of odd numbers with even, if the average is negative, " +
                "none of the number made it through the filter: %f", avg.orElse(-1.46));

        /*
        * This question demonstrates lazy evaluation. Declare the following List<Integer> ls =
        Arrays.asList(11, 11, 22, 33, 33, 55, 66);
            a. stream the List (note that this is possible because List is a Collection and Collection defines a
               stream() method); ensure only distinct (unique) numbers are streamed; check if “any match”
            11. You should get true for this.
            b. stream the List again (this is necessary because once a stream is closed by a previous terminal
        operation, you must re-create the stream); check to see if “none match” the expression
        x%11>0. Note that the terminal operation noneMatch(Predicate) needs to return false for
        every element in the stream for noneMatch() to return true. In other words, “none of them
        match this….that’s correct, none of them do; return true”. You should get true here as well.
        * */
        List<Integer> ls = Arrays.asList(11, 11, 22, 33, 33, 55, 66);
        boolean isThere11 = ls.stream().distinct().anyMatch(num -> num == 11);
        System.out.printf("Is there 11 in this distinct stream? %b", isThere11);
        boolean notDivisibleBy11 = ls.stream().noneMatch(num -> num % 11 > 0);
        System.out.printf("Are all elements not divisible by 11? %b", notDivisibleBy11);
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
