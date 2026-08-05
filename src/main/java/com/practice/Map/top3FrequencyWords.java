package com.practice.Map;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class top3FrequencyWords
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the sentence to find the frequency of top 3 words :");

        String sentence = sc.nextLine();

        String[] words = sentence.split(" ");

        Map<String, Integer> map = new HashMap<>();

        // Method 1: Using containsKey and get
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
        System.out.println("\n Frequencies of words");
        for (Map.Entry<String, Integer> entry : map.entrySet())
        {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        // sort in descending order of frequency
        List<Map.Entry<String,Integer>> ls = new ArrayList<>(map.entrySet());
        ls.sort( (e1,e2) -> e2.getValue().compareTo(e1.getValue()) );
        System.out.println("Top 3 Most Frequent Words:");
        for (int i=0; i<3 && i<ls.size(); i++)
        {
            System.out.println(ls.get(i).getKey() + " : " + ls.get(i).getValue());
        }

        // Method 2: Using getOrDefault
        Map<String, Integer> map2 = new HashMap<>();
        for (String word : words)
        {
            map2.put(word, map2.getOrDefault(word, 0) + 1);
        }
        System.out.println("\n Frequencies of words (Method 2):");
        for (Map.Entry<String, Integer> entry : map2.entrySet())
        {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        System.out.println("\n Top 3 Most Frequent Words : ");
        List<Map.Entry<String,Integer>> ls2 = new ArrayList<>(map2.entrySet());
        ls2.sort( (e1,e2) -> e2.getValue().compareTo(e1.getValue()) );
        for (int i=0; i<3 && i<ls2.size(); i++)
        {
            System.out.println(ls2.get(i).getKey() + " : " + ls2.get(i).getValue());
        }

        // Java8
        sentence = sentence.toLowerCase().replaceAll("[^a-zA-Z ]", "");

        Map<String,Long> frequencyMap = Arrays.stream(sentence.split("\\s+"))
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                        )
                );

        System.out.println("Frequnecy map : " + frequencyMap);

        // Sorting and top 3 frequent words
        frequencyMap.entrySet()
                .stream()
                .sorted(Map.Entry.<String,Long>comparingByValue().reversed())
                .limit(3)
                .forEach(entry -> System.out.println(entry.getKey() + " : " + entry.getValue()));


    }
}
