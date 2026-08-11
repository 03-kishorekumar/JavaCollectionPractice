package com.practice.Map;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class firstUniqueWord
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the sentence to find the Unique words : ");

        String sentence = sc.nextLine();

        sentence = sentence.toLowerCase().replaceAll("[^a-zA-Z ]" , "");

        String[] words = sentence.split("\\s+");

        Map<String,Integer> map = new LinkedHashMap<>();

        for (String word : words)
        {
            if (map.containsKey(word))
            {
                map.put(word,map.get(word)+1);
            }
            else
            {
                map.put(word,1);
            }
        }

        System.out.println("\n Frequencies of words : " + map);

        map.forEach((k,v) -> System.out.println(k + " : " + v));

        for (Map.Entry<String,Integer> entry : map.entrySet())
        {
            if (entry.getValue() == 1)
            {
                System.out.println("First unique word : " + entry.getKey());
                break;
            }
        }



        // Java 8
        Map<String,Long> frequencyMap = Arrays.stream(sentence.split("\\s+"))
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        LinkedHashMap::new,
                        Collectors.counting()
                        )
                );

        System.out.println("\n Frequencies of words : " + map);
        frequencyMap.forEach((k,v) -> System.out.println(k + " : " + v));

        frequencyMap.entrySet()
                .stream()
                .filter(entry -> entry.getValue() == 1)
                .findFirst()
                .ifPresent(entry -> System.out.println("First unique word : " + entry.getKey()));


    }
}
