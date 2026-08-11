package com.practice.Map;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class DuplicateWords
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the sentence to find the duplicate Characters : ");

        String sentence = sc.nextLine();

        sentence.toLowerCase().replaceAll("[^a-zA-Z ]","");

        String[] words = sentence.split("\\s+");

        Map<String,Integer> map = new LinkedHashMap<>();

        for (String word : words)
        {
            if(map.containsKey(word))
            {
                map.put(word,map.get(word)+1);
            }
            else
            {
                map.put(word,1);
            }
        }

        System.out.println("Frequencies of words : " + map);
        map.forEach((s,count)-> System.out.println(s + " : " + count));

        System.out.println("\n Duplicate Words ");
        boolean found = false;
        for (Map.Entry<String, Integer> entry : map.entrySet()) {

            if (entry.getValue() > 1) {
                System.out.println(entry.getKey() + " : " + entry.getValue());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No duplicate words found.");
        }


        // Java 8
        Map<String,Long> frequnecyMap = Arrays.stream(sentence.split("\\s+"))
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        LinkedHashMap::new,
                        Collectors.counting()
                )
                );

        System.out.println("\n Java 8 - Duplicate Words ");
        frequnecyMap.entrySet()
                .stream()
                .filter(entry -> entry.getValue() > 1)
                .forEach(entry -> System.out.println(entry.getKey() + " : " + entry.getValue()));

    }
}
