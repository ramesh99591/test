package com.abcd;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StringStreams {
    public static void main(String[] args) {
        String str = "i am abcdefgh learning java";
        String longword = Arrays.stream(str.split(" "))
                .max(Comparator.comparing(String::length)).get();
        //System.out.println("longword=="+longword);

        //reverse by word length
        List<String> list = Arrays.stream(str.split(" "))
                .sorted(Comparator.comparing(String::length).reversed()).
                collect(Collectors.toList());

        //secondLargest
        String secondLargest = Arrays.stream(str.split(" "))
                .sorted(Comparator.comparing(String::length).reversed())
                .skip(1).findFirst().get();

        //String by length
        String list2 = Arrays.stream(str.split(" ")).map(a -> a.toLowerCase())
                .sorted(Comparator.comparing(String::length).reversed()).
                collect(Collectors.joining(" "));

        Map<Character,List<String>> map = Arrays.stream(str.split(" ")).
                collect(Collectors.groupingBy(s ->s.charAt(0)));
        //{a=[am, abcdefgh], i=[i], j=[java], l=[learning]}

        System.out.println("list2==" + map);

    }
}
