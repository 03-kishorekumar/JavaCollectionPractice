package com.practice.Map;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class leastFrequentWord
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println(" Enter the sentence to find the frequency of least word : ");

        String sentence = sc.nextLine();

        sentence = sentence.toLowerCase().replaceAll("[^a-zA-Z ]","");

        String[] words = sentence.split("\\s+");

        Map<String, Integer> map = new HashMap<>();

        for (String word : words)
        {
            if (map.containsKey(word))
            {
                map.put(word, map.get(word) + 1);
            }
            else
            {
                map.put(word, 1);
            }
        }

        System.out.println("\n Frequency of word : " + map);
        map.forEach((s, count) -> System.out.println(s + " " + count));

        // Find minimum Frequency
        int min = Collections.min(map.values());

        System.out.println("\nLeast Frequent Word(s):");

        for (Map.Entry<String, Integer> entry : map.entrySet())
        {
            if (entry.getValue() == min)
            {
                System.out.println(entry.getKey() + " : " + entry.getValue());
            }
        }


        // Java 8
        Map<String,Long> frequencyMap = Arrays.stream(sentence.split("\\s+"))
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                        )
                );

        System.out.println("\nFrequency Map (Java 8): " + frequencyMap);
        frequencyMap.forEach((s, count) -> System.out.println(s + " " + count));

        Long minimumFrequency = frequencyMap.values()
                .stream()
                .min(Long::compareTo)   // compares two numbers.
                .orElse(0L);    // returns Optional<Long> because stream might be empty.

        System.out.println("\nMinimum Frequency (Java 8): " + minimumFrequency);

        frequencyMap.entrySet().stream()
                .filter(entry -> entry.getValue().equals(minimumFrequency))
                .forEach(entry -> System.out.println(entry.getKey() + " : " + entry.getValue()));
    }
}
