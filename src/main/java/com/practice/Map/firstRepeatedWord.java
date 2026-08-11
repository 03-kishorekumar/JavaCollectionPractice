package com.practice.Map;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class firstRepeatedWord
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the sentence to find first repeated word : ");

        String sentence = sc.nextLine();

        sentence = sentence.toLowerCase().replaceAll("[^a-zA-Z ]" , "");

        String[] words = sentence.split("\\s+");

        Map<String, Integer> map = new LinkedHashMap<>();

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

        System.out.println("Frequencies of word : " + map);
        map.forEach((s, count) -> System.out.println(s + " " + count));

        for (Map.Entry<String, Integer> entry : map.entrySet())
            if (entry.getValue() > 1)
            {
                System.out.println("First repeated word : " + entry.getKey());
                break;
            }


        // Java 8
        Map<String,Long> frequencyMap = Arrays.stream(sentence.split("\\s+"))
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        LinkedHashMap::new,
                        Collectors.counting()
                        )
                );

        System.out.println("Frequencies of word : " + map);
        map.forEach((s, count) -> System.out.println(s + " " + count));

        frequencyMap.entrySet()
                .stream()
                .filter(entry -> entry.getValue() > 1)
                .findFirst()
                .ifPresent(entry -> System.out.println("First repeated word : " + entry.getKey()));

    }

}
