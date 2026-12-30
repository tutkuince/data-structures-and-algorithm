package io.tince.mastering.java.collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HashMapPractice {
    static void main() {
        // Task 1: Word frequency
        // Input:  List<String> words = List.of("java", "spring", "java", "kafka", "spring", "java");
        // Expected output: {java=3, spring=2, kafka=1} (order does not matter)
        // (a) Solve it with getOrDefault
        // (b) Solve it with merge
        Map<String, Integer> wordCountMap = new HashMap<>();
        Map<String, Integer> wordCountMapWithMerge = new HashMap<>();
        List<String> words = List.of("java", "spring", "java", "kafka", "spring", "java");
        words.forEach(word -> wordCountMap.put(word, wordCountMap.getOrDefault(word, 0) + 1));
        System.out.println(wordCountMap);
        words.forEach(word -> wordCountMapWithMerge.merge(word, 1, Integer::sum));
        System.out.println(wordCountMapWithMerge);

        // Task 2: Grouping without Streams
        // Input:  List<String> names = List.of("Ali", "Ayse", "Burak", "Can", "Cem", "Ahmet");
        // Expected output: Map<Character, List<String>>
        //                  {A=[Ali, Ayse, Ahmet], B=[Burak], C=[Can, Cem]}
        // Solve it with computeIfAbsent (do not use Collectors.groupingBy)
        Map<Character, List<String>> characterNamesMap = new HashMap<>();
        List<String> names = List.of("Ali", "Ayse", "Burak", "Can", "Cem", "Ahmet");
        names.forEach(name -> {
            char firstLetter = name.charAt(0);
            characterNamesMap.computeIfAbsent(firstLetter, k -> new ArrayList<>()).add(name);
        });
        System.out.println(characterNamesMap);
    }
}
