package com.practice.Map;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class sortWordsFrequency
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the sentence want to sort words by frequency : ");

        String sentence = sc.nextLine();

        String[] words = sentence.split(" ");

        Map<String,Integer> frequencyMap = new HashMap<>();

        for (String word : words)
        {
            if (frequencyMap.containsKey(word))
            {
                frequencyMap.put(word, frequencyMap.get(word) + 1);
            }
            else
            {
                frequencyMap.put(word,1);
            }
        }

        // Convert Map into List
        List<Map.Entry<String,Integer>> ls = new ArrayList<>(frequencyMap.entrySet());

        // Sort by frequency (Descending)
        Collections.sort(ls, (e1,e2) -> e2.getValue().compareTo(e1.getValue()));

        // Print sorted words with their frequencies
        for (Map.Entry<String,Integer> entry : ls)
        {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }


        // Java 8
        sentence = sentence.toLowerCase().replaceAll("[^a-zA-Z ]", "");
        Map<String,Long> map = Arrays.stream(sentence.split("\\s+"))
                .collect(
                        Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting())
                );

        System.out.println("Frequency map: " + map);

       map.entrySet()
                .stream()
                .sorted(Map.Entry.<String,Long>comparingByValue().reversed())
                .forEach(entry -> System.out.println(entry.getKey() + " : " + entry.getValue()));


    }
}
