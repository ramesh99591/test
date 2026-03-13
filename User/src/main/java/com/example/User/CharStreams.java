package com.abcd;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CharStreams {
    public static void main(String[] args) {
        String str = "adbcgcdfc";
        String uniqueString = str.chars().mapToObj(v -> (char) v).distinct()
                .map(String::valueOf)
                .collect(Collectors.joining(""));
        //  System.out.println("uniqueString"+uniqueString);

        String sortedStr = str.chars().mapToObj(v -> (char) v).distinct()
                .sorted(Comparator.reverseOrder())
                .map(String::valueOf)
                .collect(Collectors.joining(""));
        // System.out.println("sortedStr=="+sortedStr);

        Map<Character, Long> map = str.chars().mapToObj(v -> (char) v).
                collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        Character c = str.chars().mapToObj(v -> (char) v).
                collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream().filter(a -> a.getValue() > 1).
                map(a -> a.getKey()).findFirst().get();

        Character c1 = str.chars().mapToObj(v -> (char) v).
                collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream().sorted(Map.Entry.<Character, Long>comparingByValue(Comparator.reverseOrder()).reversed())
                .map(a -> a.getKey()).findFirst().get();


        System.out.println("map==" + c);
    }
}
