package com.codewithpratik;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class StreamsTest {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();

        list.add("Amar");
        list.add("Amar");
        list.add("Akbar");

        //stream to get only those starting with A
//        list.stream()
//                .filter(s -> s.startsWith("A"))
//                .forEach(n -> System.out.println(n));

        //stream convert to uppercase
//        list.stream()
//                .map(n-> n.toUpperCase())
//                .forEach(n -> System.out.println(n));

        //stream to remove duplicates
        list.stream()
                .distinct()
                .forEach(n -> System.out.println(n));
    }

}
