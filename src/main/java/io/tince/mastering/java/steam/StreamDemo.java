package io.tince.mastering.java.steam;

import java.util.Arrays;
import java.util.List;

public class StreamDemo {
    static void main() {
        List<String> sentences = List.of("java is fun", "streams are powerful", "java rocks");
        List<Integer> numbers = List.of(1, 2, 3, 4, 5);

        // 5) Get all unique words from the sentences, sorted alphabetically.
        //    map(split) would give a stream of arrays; flatMap flattens them into one stream of words.
        List<String> sortedUniqueSentences = sentences.stream().flatMap(s -> Arrays.stream(s.split(" "))).distinct().sorted().toList();
        System.out.println(sortedUniqueSentences);

        // 6) Multiply all numbers with reduce.
        //    identity = 1, because multiplying by 1 does not change a value.
        //    (a, b) -> a * b: a = result so far, b = next element.
        Integer result = numbers.stream().reduce(1, (a, b) -> a * b);
        System.out.println(result);
    }
}
