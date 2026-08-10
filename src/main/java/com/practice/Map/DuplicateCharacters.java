package com.practice.Map;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Function;
import java.util.stream.Collectors;

public class DuplicateCharacters
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the word to find the duplicate Characters : ");

        String word = sc.nextLine().toLowerCase();

        Map<Character,Integer> map = new HashMap<>();

        for (char ch : word.toCharArray())
        {
            if (!Character.isWhitespace(ch))
            {
                map.put(ch, map.getOrDefault(ch, 0) + 1);
            }
        }

        System.out.println("\n Duplicate characters ");

        map.forEach((ch, count) -> {
            if (count > 1) {
                System.out.println(ch + " : " + count);
            }
        });

        // Java 8
        Map<Character,Long> frequencyMap = word.chars()
                .mapToObj(ch -> (char) ch)
                .filter(ch -> !Character.isWhitespace(ch))
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        LinkedHashMap::new,
                        Collectors.counting()
                        )
                );

        System.out.println("\n Duplicate characters ");
        frequencyMap.entrySet()
                .stream()
                .filter(entry -> entry.getValue() > 1)
                .forEach(entry -> System.out.println(entry.getKey() + " : " + entry.getValue()));

    }
}
