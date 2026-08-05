package com.practice.Map;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class countFrequencyLinkedHash
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the sentence to find the frequency of words : ");

        String sentence = sc.nextLine();

        String[] words = sentence.split(" ");

        Map<String,Integer> map = new LinkedHashMap<>();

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

        System.out.println("\n Frequencies count");
        for (Map.Entry<String, Integer> entry : map.entrySet())
        {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        List<Map.Entry<String, Integer>> list = new ArrayList<>(map.entrySet());
        list.sort((e1,e2) -> e2.getValue().compareTo(e1.getValue()));
        System.out.println("Descending order based on frequencies :" + list);
        for (Map.Entry<String, Integer> entry : list)
        {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        System.out.println("Top 2 words with highest frequencies:");
        for (int i=0; i<2 && i<list.size(); i++)
        {
            System.out.println(list.get(i).getKey() + " : " + list.get(i).getValue());
        }




        // Java 8
        sentence = sentence.toLowerCase().replaceAll("[^a-zA-Z ]","");
        Map<String,Long> frequencyMap = Arrays.stream(sentence.split("\\s+"))
                .collect(Collectors.groupingBy(
                        Function.identity(),        // Groups elements by themselves.
                        LinkedHashMap::new,         // Maintains insertion order
                        Collectors.counting()       // Counts occurrences of each words
                        )
                );
        System.out.println("Frequencies Map : " + frequencyMap);
        for (Map.Entry<String, Long> entry : frequencyMap.entrySet())
        {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        // Top 2 words with highest frequencies
        System.out.println("Top 2 words with highest frequencies:");
        frequencyMap.entrySet()
                .stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(2)
                .forEach(entry -> System.out.println(entry.getKey() + " : " + entry.getValue()));

    }
}
